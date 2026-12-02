package org.piepmeyer.gauguin.ui.customui

import android.content.Context
import android.content.res.Configuration
import android.icu.util.ULocale
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.content.edit
import androidx.core.os.LocaleListCompat
import org.piepmeyer.gauguin.R
import org.xmlpull.v1.XmlPullParser
import java.util.Locale

/**
 * The app's language, chosen in the UI page's first section (black-yellow-theme skill, "App
 * language").
 *
 * The choice is applied through AppCompat's per-app locales and **also kept in the fork's own
 * preferences file** ([KEY], a BCP-47 tag, empty for "System default"), then asserted again when
 * the process starts: EMUI does not keep the system's per-app locale across a sideload update,
 * and below Android 13 AppCompat keeps nothing by itself. Stored there, it travels in the export.
 *
 * The picker offers the fork's short list, [LISTED]: 日本語 and English, then the languages in
 * which upstream's strings are translated to four fifths or more, one row per language. The
 * build generates the locale declaration from the `values-*` directories; the picker filters it
 * through that list.
 */
object GauguinLanguage {
    const val KEY = "app_language"

    /** Always on top of the picker, outside the box that scrolls, in this order */
    const val PINNED_JAPANESE = "ja"
    const val PINNED_ENGLISH = "en-US"

    /**
     * The languages the picker offers. Measured on 2026-12-02 against upstream's 194 translatable
     * strings of 0.53.4: de-DE, fr and ja 100 %, ar, ru and uk 94 %, zh-CN 92 %, es 87 %,
     * zh-TW 82 %; pl 12 %, it 9 %, nl 3 % and the empty ones are left out. Measure again after
     * an upstream sync.
     */
    private val LISTED = listOf(PINNED_JAPANESE, PINNED_ENGLISH, "ar", "de-DE", "es", "fr", "ru", "uk", "zh-CN", "zh-TW")

    private fun prefs(context: Context) = context.applicationContext.getSharedPreferences(GauguinUiConfig.PREFS, Context.MODE_PRIVATE)

    /** The stored tag; empty means the system's language */
    fun tag(context: Context): String = prefs(context).getString(KEY, "").orEmpty()

    fun set(
        context: Context,
        tag: String,
    ) {
        prefs(context).edit { putString(KEY, tag) }
        apply(tag)
    }

    /** At process start: put the stored choice back, before any activity is made */
    fun reassert(context: Context) {
        val tag = tag(context)
        if (tag.isEmpty()) return
        if (AppCompatDelegate.getApplicationLocales().toLanguageTags() != tag) apply(tag)
    }

    private fun apply(tag: String) {
        AppCompatDelegate.setApplicationLocales(
            if (tag.isEmpty()) LocaleListCompat.getEmptyLocaleList() else LocaleListCompat.forLanguageTags(tag),
        )
    }

    /**
     * A context whose strings are in the chosen language. Below Android 13 the choice reaches
     * activity contexts only, so every string built off the application context or leaving the
     * app — a notification, a receiver's answer — is resolved through this.
     */
    fun localized(context: Context): Context {
        val tag = tag(context)
        if (tag.isEmpty()) return context
        val configuration = Configuration(context.resources.configuration)
        configuration.setLocale(Locale.forLanguageTag(tag))
        return context.createConfigurationContext(configuration)
    }

    /** Every language the app ships, as the build declared them */
    fun shippedTags(context: Context): List<String> {
        val resources = context.resources
        var id = 0
        for (name in listOf("_generated_res_locale_config", "locales_config")) {
            id = resources.getIdentifier(name, "xml", context.packageName)
            if (id == 0) id = resources.getIdentifier(name, "xml", "org.piepmeyer.gauguin")
            if (id != 0) break
        }
        if (id == 0) return emptyList()
        val tags = mutableListOf<String>()
        runCatching {
            val parser = resources.getXml(id)
            while (parser.next() != XmlPullParser.END_DOCUMENT) {
                if (parser.eventType == XmlPullParser.START_TAG && parser.name == "locale") {
                    parser.getAttributeValue("http://schemas.android.com/apk/res/android", "name")?.let(tags::add)
                }
            }
            parser.close()
        }
        return tags.distinct()
    }

    /** The short list, as far as the build declares it; the pinned pair is always in it */
    fun listedTags(context: Context): List<String> {
        val shipped = shippedTags(context)
        return LISTED.filter { shipped.isEmpty() || it in shipped || it == PINNED_JAPANESE || it == PINNED_ENGLISH }
    }

    /**
     * What the picker shows of one language. A language declared without a country shows the
     * flag, the country and the tag of its likely country ("ja" → Japan, "ja-JP"); what is stored
     * and applied stays the declared [tag].
     */
    class Entry(
        val tag: String,
    ) {
        val locale: Locale = Locale.forLanguageTag(tag)

        val country: String =
            locale.country.ifEmpty { runCatching { ULocale.addLikelySubtags(ULocale.forLocale(locale)).country }.getOrDefault("") }

        /** Its name in its own language; the two Chinese rows differ by script */
        val name: String
            get() {
                val language = locale.getDisplayLanguage(locale).replaceFirstChar { if (it.isLowerCase()) it.titlecase(locale) else it.toString() }
                return when (tag) {
                    "zh-CN" -> "$language (简体)"
                    "zh-TW" -> "$language (繁體)"
                    else -> language
                }
            }

        val countryName: String
            get() = if (country.isEmpty()) "" else Locale.Builder().setRegion(country).build().getDisplayCountry(locale)

        val shownTag: String
            get() = if (country.isEmpty()) locale.language else "${locale.language}-$country"

        /** The bundled flag of the country; the globe where there is none */
        val flag: Int
            get() = FLAGS[country] ?: R.drawable.sk_flag_globe
    }

    private val FLAGS =
        mapOf(
            "JP" to R.drawable.sk_flag_jp,
            "US" to R.drawable.sk_flag_us,
            "EG" to R.drawable.sk_flag_eg,
            "DE" to R.drawable.sk_flag_de,
            "ES" to R.drawable.sk_flag_es,
            "FR" to R.drawable.sk_flag_fr,
            "RU" to R.drawable.sk_flag_ru,
            "UA" to R.drawable.sk_flag_ua,
            "CN" to R.drawable.sk_flag_cn,
            "TW" to R.drawable.sk_flag_tw,
        )

    /** A language written in its own language, with its tag: "日本語 (ja-JP)" */
    fun displayName(tag: String): String {
        val entry = Entry(tag)
        return "${entry.name} (${entry.shownTag})"
    }
}
