package com.japango.app

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject

data class KanjiEntry(
    val character: String, val level: String, val meanings: List<String>,
    val onyomi: List<String>, val kunyomi: List<String>, val strokes: Int, val words: List<String>
)
data class VocabEntry(
    val word: String, val reading: String, val romaji: String,
    val meanings: List<String>, val level: String
)
data class GrammarEntry(
    val pattern: String, val meaning: String, val formation: String,
    val level: String, val example: String
)

object StudyData {
    private fun strings(array: JSONArray?): List<String> =
        if (array == null) emptyList() else (0 until array.length()).mapNotNull { array.optString(it).takeIf(String::isNotBlank) }

    fun kanji(context: Context, level: String): List<KanjiEntry> = read(context, "jlpt/kanji/${level.lowercase()}.json") { a ->
        (0 until a.length()).mapNotNull { i ->
            val o = a.optJSONObject(i) ?: return@mapNotNull null
            KanjiEntry(o.optString("character"), level, strings(o.optJSONArray("meanings")),
                strings(o.optJSONArray("onyomi")), strings(o.optJSONArray("kunyomi")),
                o.optInt("strokes"), strings(o.optJSONArray("words")).take(5))
        }
    }

    fun vocabulary(context: Context, level: String): List<VocabEntry> = read(context, "jlpt/vocab/${level.lowercase()}.json") { a ->
        (0 until a.length()).mapNotNull { i ->
            val o = a.optJSONObject(i) ?: return@mapNotNull null
            VocabEntry(o.optString("word"), o.optString("reading"), o.optString("romaji"),
                strings(o.optJSONArray("meanings")), level)
        }
    }

    fun grammar(context: Context, level: String): List<GrammarEntry> = read(context, "jlpt/grammar/${level.lowercase()}.json") { a ->
        (0 until a.length()).mapNotNull { i ->
            val o = a.optJSONObject(i) ?: return@mapNotNull null
            val examples = o.optJSONArray("examples")
            val example = examples?.optJSONObject(0)?.optString("ja").orEmpty()
            GrammarEntry(o.optString("pattern"), o.optString("meaning"), o.optString("formation"), level, example)
        }
    }

    private fun <T> read(context: Context, path: String, parse: (JSONArray) -> List<T>): List<T> =
        runCatching { context.assets.open(path).bufferedReader().use { parse(JSONArray(it.readText())) } }.getOrDefault(emptyList())
}
