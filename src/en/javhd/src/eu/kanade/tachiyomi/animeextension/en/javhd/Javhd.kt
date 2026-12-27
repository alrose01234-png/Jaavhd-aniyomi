package eu.kanade.tachiyomi.animeextension.en.javhd

import eu.kanade.tachiyomi.animesource.model.AnimeFilterList
import eu.kanade.tachiyomi.animesource.model.AnimesPage
import eu.kanade.tachiyomi.animesource.model.Hoster
import eu.kanade.tachiyomi.animesource.model.SAnime
import eu.kanade.tachiyomi.animesource.model.SAnimeEpisodeUpdate
import eu.kanade.tachiyomi.animesource.model.SEpisode
import eu.kanade.tachiyomi.animesource.model.Video
import eu.kanade.tachiyomi.animesource.online.AnimeHttpSource
import eu.kanade.tachiyomi.network.awaitSuccess
import okhttp3.Request
import org.jsoup.Jsoup
import java.net.URLEncoder

/**
 * JAVHD catalog source.
 *
 * Catalog parsing is based on the homepage HTML supplied during development.
 * The player is intentionally not resolved here: the page creates its player
 * iframe only after a user click, and the available evidence does not expose
 * a normal, supported media URL.
 */
class Javhd : AnimeHttpSource() {

    override val name = "JAVHD"
    override val baseUrl = "https://www.javhdporn.net"
    override val lang = "en"
    override val supportsLatest = true

    override suspend fun getPopularAnime(page: Int): AnimesPage {
        val url = if (page <= 1) baseUrl else "$baseUrl/page/$page/"
        return fetchListing(url)
    }

    override suspend fun getLatestUpdates(page: Int): AnimesPage {
        return getPopularAnime(page)
    }

    override suspend fun getSearchAnime(
        page: Int,
        query: String,
        filters: AnimeFilterList,
    ): AnimesPage {
        val encoded = URLEncoder.encode(query, "UTF-8")
        val url = if (page <= 1) {
            "$baseUrl/?s=$encoded"
        } else {
            "$baseUrl/page/$page/?s=$encoded"
        }
        return fetchListing(url)
    }

    private suspend fun fetchDocument(url: String) =
        client.newCall(Request.Builder().url(url).headers(headers).build())
            .awaitSuccess()
            .use { response ->
                Jsoup.parse(response.body!!.string(), url)
            }

    private suspend fun fetchListing(url: String): AnimesPage {
        val document = fetchDocument(url)
        val entries = document.select("article.thumb-block:not(.thumb-block-native-ad)")
            .mapNotNull { card ->
                val link = card.selectFirst("a.archive-entry") ?: return@mapNotNull null
                val href = link.absUrl("href").ifBlank { return@mapNotNull null }
                val title = card.selectFirst("header.entry-header span")?.text()
                    ?.trim()
                    .orEmpty()
                    .ifBlank { link.attr("title").trim() }
                    .ifBlank { return@mapNotNull null }

                val image = card.selectFirst("img.video-img, img[data-lazy-src], img[data-wpsrc]")
                val thumbnail = image?.let {
                    it.attr("data-lazy-src").ifBlank {
                        it.attr("data-wpsrc").ifBlank { it.absUrl("src") }
                    }
                }?.takeIf(String::isNotBlank)

                val views = card.selectFirst("span.views")?.text()?.trim()
                val duration = card.selectFirst("span.duration")?.text()?.trim()
                val anime = SAnime.create().apply {
                    url = href.removePrefix(baseUrl)
                    this.title = title
                    thumbnail_url = thumbnail
                    description = listOfNotNull(
                        views?.takeIf(String::isNotBlank),
                        duration?.takeIf(String::isNotBlank),
                    ).joinToString(" • ").takeIf { it.isNotBlank() }
                }
                anime
            }

        val hasNext = document.selectFirst("link[rel=next], a.next, .pagination a.next") != null
        return AnimesPage(entries, hasNext)
    }

    override suspend fun getAnimeEpisodeUpdate(
        anime: SAnime,
        episodes: List<SEpisode>,
        fetchDetails: Boolean,
        fetchEpisodes: Boolean,
    ): SAnimeEpisodeUpdate {
        val updatedAnime = if (fetchDetails) {
            val document = fetchDocument(baseUrl + anime.url)
            anime.copy().apply {
                title = document.selectFirst("h1.entry-title, .entry-title")
                    ?.text()?.trim()?.takeIf { it.isNotBlank() }
                    ?: document.selectFirst("meta[property=og:title]")?.attr("content")?.takeIf { it.isNotBlank() }
                    ?: title

                val descriptionText = document.selectFirst("#video-infos, .video-infos, .entry-content")
                    ?.text()?.trim()
                if (!descriptionText.isNullOrBlank()) description = descriptionText

                if (thumbnail_url.isNullOrBlank()) {
                    thumbnail_url = extractPlayerThumbnail(document.html())
                }
                initialized = true
            }
        } else {
            anime
        }

        val updatedEpisodes = if (fetchEpisodes) {
            listOf(
                SEpisode.create().apply {
                    url = anime.url
                    name = anime.title
                    episode_number = 1f
                    preview_url = anime.thumbnail_url
                },
            )
        } else {
            episodes
        }

        return SAnimeEpisodeUpdate(updatedAnime, updatedEpisodes)
    }

    /**
     * The JAVHD page currently exposes only a click-activated player shell in
     * the supplied HTML. Do not return the sponsored tracking link or file-host
     * download link as if either were the embedded stream.
     */
    override suspend fun getHosterList(episode: SEpisode): List<Hoster> = emptyList()

    override suspend fun getVideoList(hoster: Hoster): List<Video> = emptyList()

    private fun extractPlayerThumbnail(html: String): String? {
        val match = Regex(
            """\.responsive-player\s*\{[^}]*background(?:-image)?\s*:\s*url\(["']?([^"')]+)""",
            RegexOption.IGNORE_CASE,
        ).find(html)
        return match?.groupValues?.getOrNull(1)
    }
}
