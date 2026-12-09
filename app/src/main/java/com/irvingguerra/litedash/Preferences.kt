package com.irvingguerra.litedash

import com.irvingguerra.litedash.feature.car.StageThickness
import com.irvingguerra.litedash.feature.car.StageLook
import com.irvingguerra.litedash.feature.car.StageColor
import android.content.Context
import android.content.res.Configuration
import android.content.res.Resources
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.core.content.edit
import com.irvingguerra.litedash.core.ui.CardStyle
import com.irvingguerra.litedash.core.ui.CardBorder
import com.irvingguerra.litedash.core.ui.GlassDepth
import com.irvingguerra.litedash.feature.car.CarColors
import com.irvingguerra.litedash.feature.car.CarPaint
import com.irvingguerra.litedash.feature.car.DEFAULT_GLOSS
import com.irvingguerra.litedash.feature.car.PaintFinish
import com.irvingguerra.litedash.feature.dashboard.DashboardStore
import com.irvingguerra.litedash.feature.dashboard.bareClockAndVolume
import com.irvingguerra.litedash.feature.dashboard.Tile
import com.irvingguerra.litedash.feature.dashboard.TileTypes
import com.irvingguerra.litedash.feature.map.MapLook
import java.util.Locale
import kotlin.properties.ReadWriteProperty
import kotlin.reflect.KProperty

/** Claves y valores guardados en el dispositivo: cambiar estos nombres borraría los ajustes de quien ya tiene LiteDash. */
internal object PrefKeys {
    const val FILE = "settings"
    const val THEME = "theme"
    const val NIGHT_SOURCE = "night_source"
    const val SUN_PLACE = "sun_place"
    const val SCALE = "scale"
    const val CAR_NAME = "car_name"
    const val CAR_COLOR = "car_color_argb"
    const val CAR_FINISH = "car_finish"
    const val CAR_GLOSS = "car_gloss"
    /** Int ARGB; sin guardar = el color natural. */
    const val ACCENT_COLOR = "accent_color_argb"
    /** Las tarjetas del inicio: Int ARGB (sin guardar = la del tema), estilo y cuánto se ven (0–1). */
    const val CARD_COLOR = "card_color_argb"
    const val CARD_STYLE = "card_style"
    const val CARD_OPACITY = "card_opacity"
    /** Qué tan grueso se ve el vidrio de las tarjetas: thin, medium (sin guardar) o thick. */
    const val GLASS_DEPTH = "glass_depth"
    /** El borde de los widgets (#66): none (sin guardar), thin o thick, y su color Int ARGB (sin guardar = la interfaz). */
    const val CARD_BORDER = "card_border"
    const val CARD_BORDER_COLOR = "card_border_argb"
    /** Cuánto se oscurece (o aclara) tu fondo de pantalla en el inicio (0–[MAX_WALLPAPER_DIM]). */
    const val WALLPAPER_DIM = "wallpaper_dim"
    const val CAR_MODEL = "car_model"
    const val DESIGN = "design"
    const val DESIGN_UNDO = "design_undo"
    const val DESIGN_WALLPAPER = "design_wallpaper"
    const val MY_DESIGNS = "my_designs"
    const val BARE_CLOCK_DESIGNS = "bare_clock_designs"
    const val TRIP_HISTORY = "trip_history"
    const val HOLIDAY_LIGHTS = "holiday_lights"
    const val HOLIDAY_LIGHTS_TOP = "holiday_lights_top"
    const val HOLIDAY_LIGHTS_BAR = "holiday_lights_bar"
    const val HOLIDAY_LIGHTS_WIDGETS = "holiday_lights_widgets"
    const val WELCOME_SEEN = "welcome_seen"
    const val WELCOME_STEP = "welcome_step"
    const val DONT_ASK_HOME = "dont_ask_home"
    const val OPEN_ON_BOOT = "open_on_boot"
    const val LANGUAGE = "language"
    const val HIDDEN = "hidden_apps"
    const val DOCK = "dock"
    const val MAP_APP = "map_app"
    const val MAP_EXTERNAL = "map_external"
    const val PROJECTION_APP = "projection_app"
    const val PHONE_APP = "phone_app"
    /** Ya se pasó la app propia de los widgets Android Auto / CarPlay y Teléfono, y el aspecto del Mapa, a lo de toda la app ([Preferences.adoptWidgetApps]). */
    const val WIDGET_APPS_ADOPTED = "widget_apps_adopted"
    const val MAP_LOOK = "map_look"
    const val GUIDE_MAP_NORTH = "guide_map_north"
    const val GUIDE_CAR_VIEW = "guide_car_view"
    const val SPEED_LIMIT = "speed_limit"
    const val SPEED_ALERT = "speed_alert"
    const val SPEED_BEEP = "speed_beep"
    const val SPEED_BEEP_PATH = "speed_beep_path"
    const val SPEED_BEEP_QUIET = "speed_beep_quiet"
    const val ALERT_STOPS = "alert_stops"
    const val ALERT_BUMPS = "alert_bumps"
    const val ALERT_CAMERAS = "alert_cameras"
    const val ALERT_TOLLS = "alert_tolls"
    const val VOICE_GUIDE = "voice_guide"
    const val GUIDE_LANES = "guide_lanes"
    const val MUSIC_APP = "music_app"
    const val DRIVER_NAME = "driver_name"
    const val HOME_ADDRESS = "home_address"
    const val WORK_ADDRESS = "work_address"
    const val FAVORITE_PLACES = "favorite_places"
    const val RECENT_PLACES = "recent_places"
    const val PARKED_MODE = "parked_mode"
    const val PARKED_VIEW = "parked_view"
    const val HOME_AFTER_IDLE = "home_after_idle"
    const val WHEEL_KEYS = "wheel_keys"
    const val CAR_ANGLE = "car_angle"
    const val CAR_SPIN = "car_spin"
    const val CAR_DOORS = "car_doors"
    const val CAR_DOORS_SWAP = "car_doors_swap"
    const val CAR_STAGE = "car_stage"
    const val CAR_STAGE_COLOR = "car_stage_color"
    const val CAR_STAGE_THICKNESS = "car_stage_thickness"
    const val CAR_STAGE_GLOW = "car_stage_glow"
    const val CAR_STAGE_GLOW_COLOR = "car_stage_glow_color"
    const val BRIGHTNESS_BY_SUN = "brightness_by_sun"
    const val DAY_BRIGHTNESS = "day_brightness"
    const val NIGHT_BRIGHTNESS = "night_brightness"
    const val BRIGHTNESS_ALL_APPS = "brightness_all_apps"
    const val BRIGHTNESS_ORIGINAL = "brightness_original"
    const val ENGINE_ALERTS = "engine_alerts"
    const val FUEL_SHOW = "fuel_show"
    const val FUEL_TANK_L = "fuel_tank_l"
    const val TOP_CAR_DATA = "top_car_data"
    const val ENGINE_HOURS = "engine_hours"
    const val ENGINE_SERVICE_H = "engine_service_h"
    const val BAR_POSITION = "bar_position"
    const val BAR_SIZE = "bar_size"
    const val DRAWER_COLUMNS = "drawer_columns"
    const val BAR_VOLUME = "bar_volume"
    const val BAR_CLOCK = "bar_clock"
    const val BAR_APPS = "bar_apps"
    const val BAR_FAVORITES = "bar_favorites"
    const val BAR_VOICE = "bar_voice"
    const val BAR_MUSIC = "bar_music"
    /** Los botones de la barra en orden ([BarItem]); sin guardar, se arman de las opciones de antes. */
    const val BAR_ITEMS = "bar_items"
    const val BAR_BLUETOOTH_ADDED = "bar_bluetooth_added"
    const val BAR_HOME_ADDED = "bar_home_added"
    const val BAR_PROJECTION_ADDED = "bar_projection_added"
    const val BAR_STYLE = "bar_style"
    const val BAR_HIDDEN = "bar_hidden"
    const val NOTIFICATION_BADGES = "notification_badges"
    const val LOGO_INTRO = "logo_intro"
    const val LIGHTS_KEY = "lights_key"
    const val LIGHTS_ON = "lights_on_value"
    const val SPLIT_SCREEN = "split_screen"
    const val SPLIT_CAR_LEFT = "split_car_left"
    const val SPLIT_ROAD = "split_road"
    const val SPLIT_PENDING = "split_pending"
    const val SPLIT_FAILS = "split_fails"
    const val SPLIT_OFF_BY_FAILURE = "split_off_by_failure"
    const val TRIP_LOG = "trip_log"
    const val BEST_ACCEL = "best_0_100"
    const val STATS = "anonymous_stats"
    const val HIDE_STATUS_BAR = "hide_status_bar"
    const val KEEP_SCREEN_ON = "keep_screen_on"
    const val INTERNET_RADIO = "internet_radio"
    const val RADIO_UNIFIED = "radio_unified"
    const val TIRES_ON_CAR = "tires_on_car"
    const val TIRES_BANNER = "tires_banner"
    const val CAR_TAP = "car_tap"
    /** Boolean; sin guardar = prendido si ya hay un adaptador OBD. */
    const val OBD_MODULE = "obd_module"
    /** Boolean; la caja CAN de la pantalla ([SpdCar]), apagada de fábrica. */
    const val SPD_MODULE = "spd_module"
    const val SPEED_UNITS = "speed_units"
    const val TEMP_UNITS = "temp_units"
}

/** Las llantas sobre la pieza del auto: pastillas en las ruedas, en las esquinas o nada. */
enum class TiresOnCar(val stored: String) {
    /** Pegadas a cada rueda del auto 3D al girarlo; sin los datos de sus ruedas, en las esquinas. */
    WHEELS("wheels"), CORNERS("in_corners"), OFF("off");

    companion object {
        // "corners" es de antes de la 1.4.82, cuando solo había "Mostrar" o "No": quería decir mostrarlas.
        fun fromStored(value: String?) = entries.firstOrNull { it.stored == value } ?: WHEELS
    }
}

/** Qué hace tocar el auto 3D con Llantas activo: verlo en grande o subir a ver sus llantas. */
enum class CarTap(val stored: String) {
    BIG("big"), TIRES("tires");

    companion object {
        // De fábrica, en grande (quien eligió «Ver sus llantas» lo tiene guardado y lo conserva).
        fun fromStored(value: String?) = entries.firstOrNull { it.stored == value } ?: BIG
    }
}

/** Qué se ve en el modo estacionado: el reloj grande o tu imagen. */
enum class ParkedView(val stored: String) {
    CLOCK("clock"), IMAGE("image");

    companion object {
        fun fromStored(value: String?) = entries.firstOrNull { it.stored == value } ?: CLOCK
    }
}

/** Dónde va la barra de tus apps. AUTO = a un lado si la pantalla está acostada. */
enum class BarPosition(val stored: String) {
    // SIDE = a la izquierda (como se guardaba antes de haber derecha).
    AUTO("auto"), SIDE("side"), RIGHT("right"), BOTTOM("bottom");

    companion object {
        fun fromStored(value: String?) = entries.firstOrNull { it.stored == value } ?: AUTO
    }
}

/** Tamaño de la barra de apps (ancho al lado, alto abajo): botones e íconos a escala. */
enum class BarSize(val stored: String, val scale: Float) {
    SMALL("small", 0.82f), NORMAL("normal", 1f), LARGE("large", 1.2f);

    companion object {
        fun fromStored(value: String?) = entries.firstOrNull { it.stored == value } ?: NORMAL
    }
}

/**
 * Un botón de la barra de apps. Dónde va (principio, centro o final) lo deciden las dos divisiones
 * [SPLIT_START] y [SPLIT_END]; tus favoritas ([FAVORITES]) son un botón más. [SETTINGS] siempre va y al final:
 * sin él no habría cómo salir del inicio.
 */
enum class BarItem(val stored: String) {
    HOME("home"), APPS("apps"), MUSIC("music"), VOLUME("volume"), NAVIGATE("navigate"), BLUETOOTH("bluetooth"), PROJECTION("projection"),
    PHONE("phone"),
    VOICE("voice"), SCREEN_OFF("screen_off"), FAVORITES("favorites"), SETTINGS("settings"),

    /**
     * Las dos divisiones de la barra (no son botones): lo de antes de la primera va al principio (izquierda o
     * arriba), lo de entre las dos al centro y lo de después al final. Al acomodar se arrastran como un botón.
     */
    SPLIT_START("split1"), SPLIT_END("split2");

    val isSplit get() = this == SPLIT_START || this == SPLIT_END

    companion object {
        fun fromStored(value: String) = entries.firstOrNull { it.stored == value }

        /**
         * Ajustes al final y una sola vez; lo que no se conoce, fuera; y las dos divisiones siempre, en orden. A una
         * barra guardada sin divisiones se le ponen donde iban: alrededor de tus favoritas (eran el centro) o, sin
         * ellas, al final (todo al principio y Ajustes al final).
         */
        fun normalize(items: List<BarItem>): List<BarItem> {
            val list = items.distinct().filter { it != SETTINGS }
            val zoned = if (list.count { it.isSplit } == 2) list else {
                val plain = list.filter { !it.isSplit }
                val favorites = plain.indexOf(FAVORITES)
                if (favorites < 0) plain + SPLIT_START + SPLIT_END
                else plain.take(favorites) + SPLIT_START + FAVORITES + SPLIT_END + plain.drop(favorites + 1)
            }
            // La primera que aparece es la del principio (se pueden cruzar al arrastrarlas).
            var first = true
            return zoned.map { if (!it.isSplit) it else if (first) SPLIT_START.also { first = false } else SPLIT_END } + SETTINGS
        }

        /** [items] con [item] agregado: tus favoritas al centro; un botón, al final (antes de Ajustes). */
        fun add(items: List<BarItem>, item: BarItem): List<BarItem> {
            val all = normalize(items)
            if (item in all) return all
            val at = if (item == FAVORITES) all.indexOf(SPLIT_START) + 1 else all.size - 1
            return all.toMutableList().apply { add(at, item) }
        }

        /**
         * [items] con Android Auto / CarPlay puesto (si no lo tiene): después de Bluetooth; sin él, al final de la parte
         * donde está Navegar; sin ninguno, al final del centro (antes de la segunda división).
         */
        fun withProjection(items: List<BarItem>): List<BarItem> {
            val all = normalize(items)
            if (PROJECTION in all) return all
            val bluetooth = all.indexOf(BLUETOOTH)
            val navigate = all.indexOf(NAVIGATE)
            val at = when {
                bluetooth >= 0 -> bluetooth + 1
                navigate >= 0 -> (navigate + 1 until all.size).first { all[it].isSplit || all[it] == SETTINGS }
                else -> all.indexOf(SPLIT_END)
            }
            return normalize(all.toMutableList().apply { add(at, PROJECTION) })
        }

        /**
         * El agregado de una sola vez a una barra guardada: como [withProjection], salvo que ya tenga una app de Android
         * Auto / CarPlay entre sus favoritas PROPIAS a la vista ([ownFavorites] = sus claves de app; null = las sugeridas,
         * que ya la quitan solas si está el botón): ahí serían dos botones que abren lo mismo.
         */
        fun withProjectionOnce(items: List<BarItem>, ownFavorites: List<String>?): List<BarItem> {
            val all = normalize(items)
            val hasOwn = FAVORITES in all && ownFavorites.orEmpty().any { isProjectionPackage(it.substringBefore('/')) }
            return if (hasOwn) all else withProjection(all)
        }
    }
}

/**
 * La barra de fábrica: Inicio, Apps, volumen y Música; tus favoritas (vacías: ninguna app de fábrica); Navegar, Bluetooth,
 * Android Auto / CarPlay, voz y Ajustes. Teléfono se agrega si se quiere.
 */
private val DEFAULT_BAR = listOf(
    BarItem.HOME, BarItem.APPS, BarItem.VOLUME, BarItem.MUSIC, BarItem.FAVORITES, BarItem.NAVIGATE, BarItem.BLUETOOTH, BarItem.PROJECTION, BarItem.VOICE,
)

/** Las opciones de la barra de antes de poder editarla: si alguna se guardó, se respeta lo de esa persona. */
private val LEGACY_BAR_KEYS = listOf(PrefKeys.BAR_APPS, PrefKeys.BAR_MUSIC, PrefKeys.BAR_VOLUME, PrefKeys.BAR_FAVORITES, PrefKeys.BAR_VOICE, PrefKeys.BAR_CLOCK)

/** Cómo se ve la barra de abajo: flotante (una píldora al centro, de fábrica) o a todo lo ancho. */
enum class BarStyle(val stored: String) {
    FLOATING("floating"), FULL("full");

    companion object {
        fun fromStored(value: String?) = entries.firstOrNull { it.stored == value } ?: FLOATING
    }
}

/** [stored] es como se guarda cada tema. */
enum class ThemeMode(val stored: String) {
    DARK("dark"),
    LIGHT("light"),
    SYSTEM("system"),
    /** Claro de día y oscuro de noche (por el sol o el sensor de luz: [NightSource]). */
    SUN("sun");

    companion object {
        fun fromStored(value: String?) = entries.firstOrNull { it.stored == value }
    }
}

/** Cómo se sabe si es de noche (para el tema "Día y noche" y el brillo). */
enum class NightSource(val stored: String) {
    /** Hora del sol: funciona en cualquier pantalla. */
    SUN("sun"),
    /** Sensor de luz de la pantalla (si tiene): túneles, estacionamientos, nublado. */
    SENSOR("sensor"),
    /** Los faros del auto, por el ajuste de la pantalla que LiteDash aprende ([LightsKey]). */
    LIGHTS("lights");

    companion object {
        fun fromStored(value: String?) = entries.firstOrNull { it.stored == value }
    }
}

/**
 * Idioma de la app: "" = el del sistema. Se lee del disco una vez (antes de crear la pantalla) y después
 * se recuerda; [Preferences.language] lo cambia aquí también.
 */
object Language {
    @Volatile private var current: String? = null

    fun read(context: Context): String = current
        ?: (context.getSharedPreferences(PrefKeys.FILE, Context.MODE_PRIVATE).getString(PrefKeys.LANGUAGE, "") ?: "").also { current = it }

    internal fun changed(language: String) {
        current = language
    }
}

/**
 * El idioma con región para [language]: la del sistema si habla ese idioma (es-MX: "12.6 V"); si no, para el
 * español México, que escribe los decimales con punto (el español genérico usa coma). JVM pura para probarla.
 */
internal fun localeFor(language: String, system: Locale): Locale =
    if (system.language == language) system else Locale.forLanguageTag(if (language == "es") "es-MX" else language)

/** Idiomas de España sin paquete que con «Como el sistema» siguen en el español de la APK (no en inglés). */
private val SPANISH_FALLBACK = setOf("ca", "gl", "eu")

/**
 * Con «Como el sistema» ([Language] vacío): el idioma de la app según el del sistema ([system]). "" = el del sistema
 * tal cual (español o inglés, que vienen en la APK). Otro idioma: el paquete ya bajado de ese idioma ([downloaded]; con
 * región primero, "pt-BR" y luego "pt"); si no hay, inglés: `values/` es español, y un sistema en alemán caía ahí. No
 * baja nada. JVM pura para probarla.
 */
internal fun systemLanguage(system: Locale, downloaded: (String) -> Boolean): String {
    // toLanguageTag y no language: Android dice "in" al indonesio, y el paquete es "id".
    val language = system.toLanguageTag().substringBefore('-')
    // Catalán, gallego y vasco: el español de la APK (`values/`) les queda mejor que el inglés, como en la 1.5.14.
    if (language in BUILT_IN_LANGUAGES || language in SPANISH_FALLBACK || language == "und") return ""
    val regional = system.country.takeIf { it.isNotEmpty() }?.let { "$language-$it" }
    return listOfNotNull(regional, language).firstOrNull { isDownloadableTag(it) && downloaded(it) } ?: "en"
}

/**
 * El idioma que de verdad se ve en [base] y su paquete: el elegido en Ajustes o, con «Como el sistema», el de
 * [systemLanguage]; "" = el del sistema tal cual. Un idioma bajado que ya no está o no sirve sale en inglés.
 */
internal fun shownLanguage(base: Context): Pair<String, LanguagePack?> {
    val language = Language.read(base).ifBlank {
        systemLanguage(primaryLocale(base.resources.configuration)) { LanguagePacks.file(base, it).exists() }
    }
    if (language.isEmpty() || language in BUILT_IN_LANGUAGES) return language to null
    val pack = LanguagePacks.active(base, language) ?: return "en" to null
    return language to pack
}

/**
 * [base] con el idioma de [shownLanguage]. El ÚNICO lugar donde se aplica el idioma: las actividades al
 * crearse y los textos del contexto de la aplicación ([LiteDashApp.getResources]) pasan por aquí.
 */
fun contextWithLanguage(base: Context): Context {
    val (language, pack) = shownLanguage(base)
    if (language.isEmpty()) return base
    val system = primaryLocale(Resources.getSystem().configuration)
    // Un idioma bajado: sus textos encima del inglés de la APK ([TranslatedResources]).
    val locale = localeFor(language, system)
    val localized = base.createConfigurationContext(languageConfig(locale))
    if (pack == null) return localized
    val english = base.createConfigurationContext(languageConfig(localeFor("en", system))).resources
    return TranslatedContext(localized, english, pack, locale)
}

/**
 * Solo el idioma encima de lo del sistema (no una copia de toda la configuración): al girar la pantalla o cambiar el
 * modo noche, lo demás sigue al sistema. fontScale = 0 = "sin cambiar" (1 pisaría la letra del usuario).
 */
private fun languageConfig(locale: Locale) = Configuration().apply {
    fontScale = 0f
    setLocale(locale)
}

/**
 * Un ajuste guardado: se lee una vez al abrir, es estado de Compose (redibuja lo que lo
 * usa) y cada cambio se escribe al momento.
 */
private class Stored<T>(initial: T, private val save: (T) -> Unit) : ReadWriteProperty<Any?, T> {
    private var value by mutableStateOf(initial)
    override fun getValue(thisRef: Any?, property: KProperty<*>) = value
    override fun setValue(thisRef: Any?, property: KProperty<*>, value: T) {
        this.value = value
        save(value)
    }
}

/** Ajustes del usuario: cada cambio se guarda al momento y redibuja lo que lo usa. */
class Preferences(context: Context) {
    private val p = context.getSharedPreferences(PrefKeys.FILE, Context.MODE_PRIVATE)

    /** Es la primera vez que se abre LiteDash aquí (no una actualización): lo de fábrica nuevo solo va para ellos. */
    val freshInstall = isFreshInstall(p.contains(PrefKeys.WELCOME_SEEN), p.contains(PrefKeys.DOCK))

    init {
        keepClockAndVolumeBareInDesigns()
        if (freshInstall) p.edit {
            // Tus favoritas de la barra empiezan vacías (antes se sugerían las instaladas, y quien ya tenía LiteDash las
            // conserva).
            putString(PrefKeys.DOCK, "")
            // Arranca con el Diseño de fábrica (sus colores ya son los de fábrica; su fondo se baja cuando haya internet).
            // Quien actualiza no ve nada distinto.
            putString(PrefKeys.DESIGN, FACTORY_DESIGN.id)
            FACTORY_DESIGN.wallpaper?.let { putString(PrefKeys.DESIGN_WALLPAPER, currentWallpaper(it)) }
        }
    }

    /**
     * Como `DashboardStore.keepClockAndVolumeBare`, para lo que se guarda fuera del acomodo: tus Diseños y «Deshacer».
     * Hasta la 1.10.2 el Reloj y el Volumen no dibujaban tarjeta; al aplicar uno de antes deben verse igual. Una vez, antes
     * de leer los ajustes. Quitar cuando < 5 % de las pantallas esté en la 1.10.2 o antes según docs/usuarios.py.
     */
    private fun keepClockAndVolumeBareInDesigns() {
        if (p.getBoolean(PrefKeys.BARE_CLOCK_DESIGNS, false)) return
        p.edit {
            for (key in listOf(PrefKeys.MY_DESIGNS, PrefKeys.DESIGN_UNDO)) p.getString(key, null)?.let { putString(key, bareLayouts(it)) }
            putBoolean(PrefKeys.BARE_CLOCK_DESIGNS, true)
        }
    }

    private fun bool(key: String, default: Boolean) = Stored(p.getBoolean(key, default)) { p.edit { putBoolean(key, it) } }
    private fun int(key: String, default: Int) = Stored(p.getInt(key, default)) { p.edit { putInt(key, it) } }
    private fun float(key: String, default: Float) = Stored(p.getFloat(key, default)) { p.edit { putFloat(key, it) } }
    private fun string(key: String) = Stored(p.getString(key, null)) { p.edit { putString(key, it) } }
    private fun <T> mapped(key: String, read: (String?) -> T, write: (T) -> String?) =
        Stored(read(p.getString(key, null))) { p.edit { putString(key, write(it)) } }

    var theme by mapped(PrefKeys.THEME, { ThemeMode.fromStored(it) ?: ThemeMode.DARK }, { it.stored })

    var nightSource by mapped(PrefKeys.NIGHT_SOURCE, { NightSource.fromStored(it) ?: NightSource.SUN }, { it.stored })

    /** La última posición buena para el amanecer y el atardecer ("lat,lon", [Daylight]); null = nunca hubo una. */
    var sunPlace by string(PrefKeys.SUN_PLACE)

    var scale by float(PrefKeys.SCALE, 1f)

    /** null = todavía no lo nombra (se muestra "Mi auto"). */
    var carName by string(PrefKeys.CAR_NAME)

    private var _carColor by mutableIntStateOf(p.getInt(PrefKeys.CAR_COLOR, CarColors[0].toArgb()))
    var carColor: Color
        get() = Color(_carColor)
        set(v) { _carColor = v.toArgb(); p.edit { putInt(PrefKeys.CAR_COLOR, _carColor) } }

    /** Mientras se arrastra el selector: el auto cambia en vivo y se guarda al soltar ([carColor]). */
    fun previewCarColor(v: Color) {
        _carColor = v.toArgb()
    }

    /** Acabado de la pintura del auto (de fábrica, Satinado: la pintura del paquete). */
    var paintFinish by mapped(PrefKeys.CAR_FINISH, PaintFinish::fromStored) { it.stored }

    private var _paintGloss by mutableFloatStateOf(p.getFloat(PrefKeys.CAR_GLOSS, DEFAULT_GLOSS))
    /** Cuánto brilla la pintura Brillante o Metálica (0–1). */
    var paintGloss: Float
        get() = _paintGloss
        set(v) { _paintGloss = v; p.edit { putFloat(PrefKeys.CAR_GLOSS, v) } }

    /** Mientras se arrastra el deslizador: el auto cambia en vivo y se guarda al soltar ([paintGloss]). */
    fun previewPaintGloss(v: Float) {
        _paintGloss = v
    }

    /** Cómo se pinta el auto 3D: color, acabado y brillo. */
    val carPaint get() = CarPaint(carColor, paintFinish, paintGloss)

    // El color de la interfaz; null = el natural (ámbar, con lo principal en blanco o negro).
    private var _accent by mutableStateOf(if (p.contains(PrefKeys.ACCENT_COLOR)) p.getInt(PrefKeys.ACCENT_COLOR, 0) else null)
    var accentColor: Color?
        get() = _accent?.let { Color(it) }
        set(v) {
            _accent = v?.toArgb()
            p.edit { if (v == null) remove(PrefKeys.ACCENT_COLOR) else putInt(PrefKeys.ACCENT_COLOR, v.toArgb()) }
        }

    /** Mientras se arrastra el selector: la interfaz cambia en vivo y se guarda al soltar ([accentColor]). */
    fun previewAccent(v: Color) {
        _accent = v.toArgb()
    }

    // El color de las tarjetas de toda la app; null = el del tema.
    private var _card by mutableStateOf(if (p.contains(PrefKeys.CARD_COLOR)) p.getInt(PrefKeys.CARD_COLOR, 0) else null)
    var cardColor: Color?
        get() = _card?.let { Color(it) }
        set(v) {
            _card = v?.toArgb()
            p.edit { if (v == null) remove(PrefKeys.CARD_COLOR) else putInt(PrefKeys.CARD_COLOR, v.toArgb()) }
        }

    /** Mientras se arrastra el selector: las tarjetas cambian en vivo y se guarda al soltar ([cardColor]). */
    fun previewCardColor(v: Color) {
        _card = v.toArgb()
    }

    /** Lisas o de vidrio (lo de fábrica). */
    var cardStyle by mapped(PrefKeys.CARD_STYLE, CardStyle::fromStored) { it.stored }

    /** Qué tan grueso se ve el vidrio: fino, medio (lo de fábrica) o grueso. */
    var glassDepth by mapped(PrefKeys.GLASS_DEPTH, GlassDepth::fromStored) { it.stored }

    /** El borde de los widgets del inicio (#66): sin borde (lo de fábrica), fino o grueso. */
    var cardBorder by mapped(PrefKeys.CARD_BORDER, CardBorder::fromStored) { it.stored }

    // El color del borde; null = el de la interfaz.
    private var _border by mutableStateOf(if (p.contains(PrefKeys.CARD_BORDER_COLOR)) p.getInt(PrefKeys.CARD_BORDER_COLOR, 0) else null)
    var cardBorderColor: Color?
        get() = _border?.let { Color(it) }
        set(v) {
            _border = v?.toArgb()
            p.edit { if (v == null) remove(PrefKeys.CARD_BORDER_COLOR) else putInt(PrefKeys.CARD_BORDER_COLOR, v.toArgb()) }
        }

    /** Mientras se arrastra el selector: los bordes cambian en vivo y se guarda al soltar ([cardBorderColor]). */
    fun previewCardBorderColor(v: Color) {
        _border = v.toArgb()
    }

    // Cuánto se ven las de vidrio (0–1); se arrastra en vivo y se guarda al soltar.
    private var _cardOpacity by mutableFloatStateOf(p.getFloat(PrefKeys.CARD_OPACITY, DEFAULT_CARD_OPACITY))
    var cardOpacity: Float
        get() = _cardOpacity
        set(v) {
            _cardOpacity = v
            p.edit { putFloat(PrefKeys.CARD_OPACITY, v) }
        }

    fun previewCardOpacity(v: Float) {
        _cardOpacity = v
    }

    // Oscurecer el fondo (tu imagen en el inicio); se arrastra en vivo y se guarda al soltar.
    private var _wallpaperDim by mutableFloatStateOf(p.getFloat(PrefKeys.WALLPAPER_DIM, DEFAULT_WALLPAPER_DIM).coerceIn(0f, MAX_WALLPAPER_DIM))
    var wallpaperDim: Float
        get() = _wallpaperDim
        set(v) {
            _wallpaperDim = v
            p.edit { putFloat(PrefKeys.WALLPAPER_DIM, v) }
        }

    fun previewWallpaperDim(v: Float) {
        _wallpaperDim = v
    }

    /** Id del auto del catálogo que se muestra; null = el sedán genérico. */
    var carModel by string(PrefKeys.CAR_MODEL)

    /** El último Diseño que se aplicó ([Design.id]); null = ninguno (quien ya tenía LiteDash antes de los Diseños). */
    var design by string(PrefKeys.DESIGN)

    /** Lo de antes del último Diseño, para «Deshacer» ([DesignUndo]); null = no hay qué deshacer. */
    var designUndo by string(PrefKeys.DESIGN_UNDO)

    /** El fondo de LiteDash de un Diseño que espera internet para bajarse (solo una vez); null = ninguno. */
    var designWallpaper by string(PrefKeys.DESIGN_WALLPAPER)

    /** Los Diseños que guardaste ([MyDesign], en JSON); null = ninguno. */
    var myDesigns by string(PrefKeys.MY_DESIGNS)

    /** Guardar cada viaje terminado (distancia y tiempo, sin lugares) para verlo en LiteDash Connect. */
    var tripHistory by bool(PrefKeys.TRIP_HISTORY, true)

    /** «Girar solo»: el auto del inicio da vueltas despacio mientras nadie lo toca (#54). */
    var carSpin by bool(PrefKeys.CAR_SPIN, false)
    /** Puertas abiertas de la caja CAN sobre el auto (D#117; solo pantallas que las dan). */
    var carDoors by bool(PrefKeys.CAR_DOORS, false)
    /** Las delanteras al revés (autos con volante a la derecha). */
    var carDoorsSwap by bool(PrefKeys.CAR_DOORS_SWAP, false)
    var carStage by bool(PrefKeys.CAR_STAGE, false)
    var carStageColor by mapped(PrefKeys.CAR_STAGE_COLOR, StageColor::fromStored) { it.stored }
    var carStageThickness by mapped(PrefKeys.CAR_STAGE_THICKNESS, StageThickness::fromStored) { it.stored }
    var carStageGlow by bool(PrefKeys.CAR_STAGE_GLOW, true)

    // El color de la luz de la orilla; null = el de la interfaz.
    private var _stageGlow by mutableStateOf(if (p.contains(PrefKeys.CAR_STAGE_GLOW_COLOR)) p.getInt(PrefKeys.CAR_STAGE_GLOW_COLOR, 0) else null)
    var carStageGlowColor: Color?
        get() = _stageGlow?.let { Color(it) }
        set(v) {
            _stageGlow = v?.toArgb()
            p.edit { if (v == null) remove(PrefKeys.CAR_STAGE_GLOW_COLOR) else putInt(PrefKeys.CAR_STAGE_GLOW_COLOR, v.toArgb()) }
        }

    /** Mientras se arrastra el selector: la luz cambia en vivo y se guarda al soltar ([carStageGlowColor]). */
    fun previewCarStageGlowColor(v: Color) {
        _stageGlow = v.toArgb()
    }

    /** La plataforma del auto como se eligió; null si está apagada. */
    val carStageLook: StageLook?
        get() = if (carStage) StageLook(carStageColor, carStageThickness, carStageGlow, carStageGlowColor) else null

    var welcomeSeen by bool(PrefKeys.WELCOME_SEEN, false)

    /** Se guarda porque Android reinicia la app al volverla pantalla de inicio. */
    var welcomeStep by int(PrefKeys.WELCOME_STEP, 0)

    /** El usuario pidió no volver a ver el aviso de "hazlo tu pantalla de inicio". */
    var dontAskHome by bool(PrefKeys.DONT_ASK_HOME, false)

    /** Abrir LiteDash al encender la pantalla ([BootLaunch]); apagado de fábrica. */
    var openOnBoot by bool(PrefKeys.OPEN_ON_BOOT, false)

    /** "" (sistema), "es", "en" o un idioma bajado ("tr", [LanguagePacks]). Cambiarlo reabre la actividad: se escribe al instante (commit). */
    var language by Stored(p.getString(PrefKeys.LANGUAGE, "") ?: "") {
        p.edit(commit = true) { putString(PrefKeys.LANGUAGE, it) }
        Language.changed(it)
    }

    /** Apps que no salen en el cajón ([com.irvingguerra.litedash.feature.apps.App.key]). */
    var hidden by Stored(p.getStringSet(PrefKeys.HIDDEN, emptySet())!!.toSet()) { p.edit { putStringSet(PrefKeys.HIDDEN, it) } }

    /** Apps fijas en el dock ([com.irvingguerra.litedash.feature.apps.App.key]); null = las sugeridas. */
    var dock by mapped(PrefKeys.DOCK, { v -> v?.split('\n')?.filter { it.isNotBlank() } }, { it?.joinToString("\n") })

    /** App de navegación elegida ([com.irvingguerra.litedash.feature.apps.App.key]); null = la primera instalada. */
    var mapApp by string(PrefKeys.MAP_APP)

    /** Usar tu app de mapas: el toque al widget Mapa, Casa/Trabajo, la barra y el volante la abren (apagado de fábrica: el mapa de LiteDash). */
    var mapExternal by bool(PrefKeys.MAP_EXTERNAL, false)

    /** Tu app de Android Auto / CarPlay ([com.irvingguerra.litedash.feature.apps.App.key]); null = la que encuentre LiteDash ([projectionChoice]). */
    var projectionApp by string(PrefKeys.PROJECTION_APP)

    /** Tu app de llamadas ([com.irvingguerra.litedash.feature.apps.App.key]): la abren el widget Teléfono, la barra y el volante; null = el marcador. */
    var phoneApp by string(PrefKeys.PHONE_APP)

    /**
     * Hasta la 1.5.15 los widgets Android Auto / CarPlay y Teléfono guardaban su propia app (en sus datos) y el Mapa su
     * propio aspecto; ahora hay uno solo para toda la app. Una vez, al arrancar y antes de cargar el inicio: lo del acomodo
     * guardado más nuevo pasa a ser lo de toda la app (si no había otro elegido) y esos widgets se quedan sin su app (los
     * datos del Mapa se quedan: ya no se leen) ([WidgetAdoption]).
     * Quitar cuando < 5 % de las pantallas esté antes de la 1.5.16 según docs/usuarios.py.
     */
    fun adoptWidgetApps(store: DashboardStore) {
        if (p.getBoolean(PrefKeys.WIDGET_APPS_ADOPTED, false)) return
        p.edit { putBoolean(PrefKeys.WIDGET_APPS_ADOPTED, true) }
        val found = WidgetAdoption()
        store.changeDataEverywhere(found::visit)
        if (projectionApp == null) found.projection?.let { projectionApp = it }
        if (phoneApp == null) found.phone?.let { phoneApp = it }
        if (mapLook == null) found.mapLook?.let { mapLook = it }
    }

    /**
     * El mapa de la guía (vista Flecha) plano y al norte en vez de inclinado hacia donde vas (botón de la brújula).
     * Reemplaza a `guide_map_heading` (hasta la 1.5.16, de fábrica al norte): ahora de fábrica va inclinado.
     */
    var guideMapNorth by bool(PrefKeys.GUIDE_MAP_NORTH, false)

    /** Navegando en un mapa grande (widget o en grande): la vista Auto (tu auto de espaldas) en vez de la Flecha. */
    var guideCarView by bool(PrefKeys.GUIDE_CAR_VIEW, false)

    /** El letrero del límite de velocidad de la calle (de tus mapas bajados) en la guía y el mapa. */
    var speedLimit by bool(PrefKeys.SPEED_LIMIT, true)

    /** Cuándo el letrero se pone rojo: nombre de [com.irvingguerra.litedash.SpeedAlert]; null = de fábrica (+5). */
    var speedAlert by string(PrefKeys.SPEED_ALERT)

    /** Pita al pasarte del límite (cuando el letrero se pone rojo); de fábrica no. */
    var speedBeep by bool(PrefKeys.SPEED_BEEP, false)

    /** Por dónde suena el pitido: nombre de [com.irvingguerra.litedash.BeepPath]; null = de fábrica (como música). */
    var speedBeepPath by string(PrefKeys.SPEED_BEEP_PATH)

    /** Tras cuánto tiempo seguido pasado deja de pitar: nombre de [com.irvingguerra.litedash.BeepQuiet]; null = nunca. */
    var speedBeepQuiet by string(PrefKeys.SPEED_BEEP_QUIET)

    /** Avisos del camino en la guía (de tus mapas bajados): altos, topes y casetas de fábrica sí; radares no (su aviso es ilegal en algunos países). */
    var alertStops by bool(PrefKeys.ALERT_STOPS, true)
    var alertBumps by bool(PrefKeys.ALERT_BUMPS, true)
    var alertCameras by bool(PrefKeys.ALERT_CAMERAS, false)
    var alertTolls by bool(PrefKeys.ALERT_TOLLS, true)

    /** La guía dice las vueltas, la llegada y los avisos con la voz de la pantalla (de fábrica sí). */
    var voiceGuide by bool(PrefKeys.VOICE_GUIDE, true)

    /** La guía muestra los carriles (cuáles sirven para la vuelta, en la tarjeta y en la vista Auto); de fábrica sí. */
    var guideLanes by bool(PrefKeys.GUIDE_LANES, true)

    /** El aspecto del mapa de LiteDash ([com.irvingguerra.litedash.feature.map.MapLook.encode]); null = el de fábrica. */
    var mapLook by string(PrefKeys.MAP_LOOK)

    /** La app de música de antes de la 1.4.116: solo se lee al arrancar para pasarla a `MusicRepository.preferred`, que es la que vale. Quitar cuando < 5 % de las pantallas esté antes de la 1.4.140 según docs/usuarios.py. */
    val musicApp: String? get() = p.getString(PrefKeys.MUSIC_APP, null)

    /** Nombre de quien maneja, para saludarlo; null = sin saludo. */
    var driverName by string(PrefKeys.DRIVER_NAME)

    /** Dirección de Casa para el atajo del widget Mapa; null = sin guardar. */
    var homeAddress by string(PrefKeys.HOME_ADDRESS)

    /** Dirección de Trabajo para el atajo del widget Mapa; null = sin guardar. */
    var workAddress by string(PrefKeys.WORK_ADDRESS)

    /** Tus lugares favoritos del buscador del mapa (JSON de [placesToJson]); null = ninguno. */
    var favoritePlaces by string(PrefKeys.FAVORITE_PLACES)

    /** Tus últimos destinos del buscador (JSON, el más nuevo primero); se quedan en la pantalla. */
    var recentPlaces by string(PrefKeys.RECENT_PLACES)

    /** Reloj grande tras unos minutos sin tocar el inicio. */
    var parkedMode by bool(PrefKeys.PARKED_MODE, true)

    /** Minutos sin tocar en el cajón o en Ajustes para volver solo al inicio; 0 = nunca (de fábrica). */
    var homeAfterIdle by int(PrefKeys.HOME_AFTER_IDLE, 0)

    /** Lo que muestra el modo estacionado (de fábrica, el reloj). */
    var parkedView by mapped(PrefKeys.PARKED_VIEW, ParkedView::fromStored) { it.stored }

    /** Dónde va la barra de tus apps: a un lado, abajo o según la pantalla. */
    var barPosition by mapped(PrefKeys.BAR_POSITION, BarPosition::fromStored) { it.stored }
    var barSize by mapped(PrefKeys.BAR_SIZE, BarSize::fromStored) { it.stored }
    /** Columnas del cajón de apps: 0 = automático (las que quepan), si no 4–8 ([DRAWER_COLUMN_CHOICES]). */
    var drawerColumns by int(PrefKeys.DRAWER_COLUMNS, 0)
    var barStyle by mapped(PrefKeys.BAR_STYLE, BarStyle::fromStored) { it.stored }

    /** La barra de LiteDash oculta: solo se ve al acomodar el inicio (de ahí se entra a Ajustes). */
    var barHidden by bool(PrefKeys.BAR_HIDDEN, false)

    /** El punto en el icono de las apps con avisos sin atender (barra y cajón); de fábrica no. */
    var notificationBadges by bool(PrefKeys.NOTIFICATION_BADGES, false)

    /** Los botones de la barra en orden, con sus dos divisiones (siempre con Ajustes al final, [BarItem.normalize]). */
    var barItems: List<BarItem>
        get() = storedBarItems
        set(value) {
            storedBarItems = BarItem.normalize(value)
        }
    /** El botón de Inicio llegó en la 1.5.9: una sola vez se le pone, al principio, a quien ya tenía su barra. Si luego lo quita, no regresa. */
    fun addHomeToBar() {
        if (p.getBoolean(PrefKeys.BAR_HOME_ADDED, false)) return
        p.edit { putBoolean(PrefKeys.BAR_HOME_ADDED, true) }
        val items = barItems
        if (BarItem.HOME !in items) barItems = listOf(BarItem.HOME) + items
    }

    /**
     * El botón de Android Auto / CarPlay llegó después de la 1.5.14 (Irving: de fábrica, como Bluetooth): una sola vez
     * se le pone a quien ya tenía su barra ([BarItem.withProjectionOnce]: no a quien ya tiene ZLink, CarPlay… entre sus
     * favoritas propias). Si luego lo quita, no regresa.
     */
    fun addProjectionToBar() {
        if (p.getBoolean(PrefKeys.BAR_PROJECTION_ADDED, false)) return
        p.edit { putBoolean(PrefKeys.BAR_PROJECTION_ADDED, true) }
        val items = barItems
        // Se marca como hecho aunque no se agregue (ya la tenía de favorita): así no aparece después.
        if (BarItem.PROJECTION !in items) barItems = BarItem.withProjectionOnce(items, dock)
    }

    /**
     * El botón de Bluetooth llegó a la barra en la 1.4.140 (Irving: "por defecto, como el del mapa"): una
     * sola vez se le pone, junto al de navegar, a quien ya tenía su barra. Si luego lo quita, no regresa.
     */
    fun addBluetoothToBar() {
        if (p.getBoolean(PrefKeys.BAR_BLUETOOTH_ADDED, false)) return
        p.edit { putBoolean(PrefKeys.BAR_BLUETOOTH_ADDED, true) }
        val items = barItems
        if (BarItem.BLUETOOTH in items) return
        val after = items.indexOf(BarItem.NAVIGATE).takeIf { it >= 0 } ?: (items.size - 2)
        barItems = items.toMutableList().apply { add(after + 1, BarItem.BLUETOOTH) }
    }

    private var storedBarItems by mapped(
        PrefKeys.BAR_ITEMS,
        { v -> BarItem.normalize(v?.split(',')?.mapNotNull(BarItem::fromStored) ?: legacyBarItems()) },
        { items -> BarItem.normalize(items).joinToString(",") { it.stored } },
    )

    /**
     * Los botones como se veían antes de poder editar la barra (Plan Widgets): de los interruptores y del
     * lugar del volumen de Ajustes → Barra de apps. Solo se leen mientras no se guarde una lista.
     * Quitar cuando < 5 % de las pantallas esté antes de la 1.4.140 según docs/usuarios.py.
     */
    private fun legacyBarItems(): List<BarItem> {
        // Quien nunca tocó la barra: la de fábrica (Irving, 2026-11-09).
        if (LEGACY_BAR_KEYS.none(p::contains)) return DEFAULT_BAR
        val volume = p.getString(PrefKeys.BAR_VOLUME, null) ?: "end"
        return listOfNotNull(
            BarItem.APPS.takeIf { p.getBoolean(PrefKeys.BAR_APPS, true) },
            BarItem.MUSIC.takeIf { p.getBoolean(PrefKeys.BAR_MUSIC, true) },
            BarItem.VOLUME.takeIf { volume == "start" },
            BarItem.FAVORITES.takeIf { p.getBoolean(PrefKeys.BAR_FAVORITES, true) },
            BarItem.VOLUME.takeIf { volume == "end" },
            BarItem.VOICE.takeIf { p.getBoolean(PrefKeys.BAR_VOICE, false) },
        )
    }

    /** Abrir las apps de mapa y música en pantalla dividida, con el auto al lado (solo acostada). */
    var splitScreen by bool(PrefKeys.SPLIT_SCREEN, false)

    /** En pantalla dividida, el auto va a la izquierda (si no, a la derecha). */
    var splitCarLeft by bool(PrefKeys.SPLIT_CAR_LEFT, true)

    /** En pantalla dividida, al lado del mapa va la carretera (si no, el auto 3D). */
    var splitRoad by bool(PrefKeys.SPLIT_ROAD, false)

    /**
     * Hora (ms) del intento de dividir que aún no se arma; 0 = ninguno (#61). Con commit: si al dividir se cierra el sistema
     * y se lleva el proceso, el intento debe quedar escrito para contarlo como fallido al siguiente.
     */
    var splitPending: Long
        get() = p.getLong(PrefKeys.SPLIT_PENDING, 0L)
        set(v) { p.edit(commit = true) { putLong(PrefKeys.SPLIT_PENDING, v) } }

    /** Intentos seguidos en que la división no se armó (#61). */
    var splitFails by int(PrefKeys.SPLIT_FAILS, 0)

    /** La pantalla dividida se apagó sola porque no se armaba (#61): Ajustes lo dice. */
    var splitOffByFailure by bool(PrefKeys.SPLIT_OFF_BY_FAILURE, false)

    /**
     * El interruptor de la radio por internet de antes de la 1.4.112: solo se lee al arrancar para pasar
     * a la radio escogida (`MusicRepository.radioInternet`), que es la que vale. null = ya se pasó.
     * Quitar cuando < 5 % de las pantallas esté antes de la 1.4.140 según docs/usuarios.py.
     */
    fun legacyInternetRadio(): Boolean? =
        if (p.getBoolean(PrefKeys.RADIO_UNIFIED, false)) null else p.getBoolean(PrefKeys.INTERNET_RADIO, false)

    /** Ya se pasó [legacyInternetRadio] a la radio escogida. */
    fun internetRadioUnified() = p.edit { putBoolean(PrefKeys.RADIO_UNIFIED, true) }

    /** Guardar un resumen de cada viaje con el OBD conectado (apagado de fábrica). */
    var tripLog by bool(PrefKeys.TRIP_LOG, false)

    /** Ocultar la barra de Android de arriba (se asoma deslizando desde arriba); apagado de fábrica. */
    var hideStatusBar by bool(PrefKeys.HIDE_STATUS_BAR, false)

    /** Que la pantalla no se apague mientras LiteDash está a la vista (bandera de la ventana); apagado de fábrica. */
    var keepScreenOn by bool(PrefKeys.KEEP_SCREEN_ON, false)

    /** Contar esta pantalla en las estadísticas anónimas (ver [Stats]); prendido de fábrica. */
    var stats by bool(PrefKeys.STATS, true)

    /** El mejor 0 a 100 (segundos); 0 = todavía no hay. */
    var bestAccel by float(PrefKeys.BEST_ACCEL, 0f)

    /** Llantas sobre la pieza del auto (con una fuente de llantas elegida). */
    var tiresOnCar by mapped(PrefKeys.TIRES_ON_CAR, TiresOnCar::fromStored) { it.stored }

    /** Al tocar el auto 3D con Llantas activo. */
    var carTap by mapped(PrefKeys.CAR_TAP, CarTap::fromStored) { it.stored }

    /** El módulo OBD prendido o apagado; null = nunca se tocó (ver [Dependencies.obdModule]). */
    var obdModule by Stored(if (p.contains(PrefKeys.OBD_MODULE)) p.getBoolean(PrefKeys.OBD_MODULE, false) else null) { v ->
        p.edit { if (v == null) remove(PrefKeys.OBD_MODULE) else putBoolean(PrefKeys.OBD_MODULE, v) }
    }

    /** El módulo «Caja CAN de la pantalla» ([SpdCar]): apagado de fábrica y solo se ofrece donde está comprobada. */
    var spdModule by bool(PrefKeys.SPD_MODULE, false)

    /** Aviso arriba del inicio cuando una llanta tiene problema. */
    var tiresBanner by bool(PrefKeys.TIRES_BANNER, true)

    /** Velocidad y distancia: automático (según idioma y región), km o millas. */
    var speedUnits by mapped(PrefKeys.SPEED_UNITS, SpeedUnits::fromStored) { it.stored }

    /** Temperatura: automático (según idioma y región), °C o °F. */
    var tempUnits by mapped(PrefKeys.TEMP_UNITS, TempUnits::fromStored) { it.stored }

    /** La gasolina en % (de fábrica) o en volumen con [fuelTankL] (Taller → Adaptador y viajes). */
    var fuelShow by mapped(PrefKeys.FUEL_SHOW, FuelShow::fromStored) { it.stored }

    /** Tamaño del tanque en litros (0 = sin escribir); se escribe en galones con unidades de EE. UU. */
    var fuelTankL by float(PrefKeys.FUEL_TANK_L, 0f)

    /** Horómetro del Taller: cuenta las horas con el motor encendido (apagado de fábrica). */
    var engineHours by bool(PrefKeys.ENGINE_HOURS, false)

    /** Aviso de servicio cada tantas horas de motor ([ENGINE_SERVICE_HOURS]); 0 = sin aviso. */
    var engineServiceH by int(PrefKeys.ENGINE_SERVICE_H, 0)

    /**
     * Los datos del auto que van en la barra de arriba, junto a la hora (Taller → Adaptador y viajes): señales de los
     * medidores y el horómetro ([TOP_ENGINE_HOURS]), en su orden, hasta [TOP_CAR_DATA_MAX]. Vacía (de fábrica) = ninguno.
     */
    var topCarData by mapped(
        PrefKeys.TOP_CAR_DATA,
        { stored -> stored.orEmpty().split(',').filter { gaugeOf(it) != null || it == TOP_ENGINE_HOURS }.distinct().take(TOP_CAR_DATA_MAX) },
        { it.joinToString(",").ifEmpty { null } },
    )

    /** Las unidades que se ven ahora (estado de Compose: cambia al elegir otras, cambiar el idioma o el tanque). */
    val units: UnitChoice
        get() = resolveUnits(speedUnits, tempUnits, imperialUnits(language)).copy(fuelTankL = fuelTankFor(fuelShow, fuelTankL))

    /** Con el OBD conectado: avisar de motor caliente o batería que no carga. */
    var engineAlerts by bool(PrefKeys.ENGINE_ALERTS, true)

    /** Al abrir LiteDash, el logo se arma (o aparece tu imagen) unos instantes; prendida de fábrica (Irving, 2026-11-11). */
    var logoIntro by bool(PrefKeys.LOGO_INTRO, true)

    /** Luces navideñas: el interruptor general (solo se ven en su temporada, `holidaySeason`) y dónde van: arriba, en la barra y en los widgets. */
    var holidayLights by bool(PrefKeys.HOLIDAY_LIGHTS, false)
    var holidayLightsTop by bool(PrefKeys.HOLIDAY_LIGHTS_TOP, true)
    var holidayLightsBar by bool(PrefKeys.HOLIDAY_LIGHTS_BAR, true)
    var holidayLightsWidgets by bool(PrefKeys.HOLIDAY_LIGHTS_WIDGETS, true)

    /** Ajuste de la pantalla que dice si los faros están prendidos ("tabla/nombre"); null = sin aprender. */
    var lightsKey by string(PrefKeys.LIGHTS_KEY)

    /** El valor de ese ajuste con los faros prendidos. */
    var lightsOnValue by string(PrefKeys.LIGHTS_ON)

    /** Hacia dónde dejó girado el auto en el inicio (fracción de vuelta); null = tres cuartos. */
    var carAngle by Stored(p.getFloat(PrefKeys.CAR_ANGLE, -1f).takeIf { it >= 0f }) { p.edit { putFloat(PrefKeys.CAR_ANGLE, it ?: -1f) } }

    /** Botón del volante (código de tecla de Android) → acción guardada ([WheelAction.stored]). */
    var wheelKeys by mapped(
        PrefKeys.WHEEL_KEYS,
        { v ->
            (v ?: "").lines().mapNotNull { line ->
                val (code, action) = line.split('=', limit = 2).takeIf { it.size == 2 } ?: return@mapNotNull null
                code.toIntOrNull()?.let { it to action }
            }.toMap()
        },
        { m -> m.entries.joinToString("\n") { "${it.key}=${it.value}" } },
    )

    /** Brillo de día y de noche según el sol (apagado = el brillo del sistema, sin tocarlo). */
    var brightnessBySun by bool(PrefKeys.BRIGHTNESS_BY_SUN, false)

    /** Por ciento, de 10 a 100. */
    var dayBrightness by int(PrefKeys.DAY_BRIGHTNESS, 100)

    /** Por ciento, de 10 a 100. */
    var nightBrightness by int(PrefKeys.NIGHT_BRIGHTNESS, 40)

    /** También en las demás apps (cambia el brillo del sistema; pide "modificar ajustes del sistema"). */
    var brightnessAllApps by bool(PrefKeys.BRIGHTNESS_ALL_APPS, false)

    /**
     * El brillo del sistema como estaba antes de que LiteDash lo cambiara ("modo,nivel"):
     * se regresa al apagar el brillo en todas las apps. null = LiteDash no lo ha tocado.
     */
    var brightnessOriginal: Pair<Int, Int>?
        get() = p.getString(PrefKeys.BRIGHTNESS_ORIGINAL, null)?.split(',')?.mapNotNull { it.toIntOrNull() }
            ?.takeIf { it.size == 2 }?.let { it[0] to it[1] }
        set(v) = p.edit { putString(PrefKeys.BRIGHTNESS_ORIGINAL, v?.let { "${it.first},${it.second}" }) }
}

/** De fábrica, el vidrio va como cristal: sin relleno (el control «Cuánto se ven» lo llena). */
const val DEFAULT_CARD_OPACITY = com.irvingguerra.litedash.core.ui.MIN_OPACITY

/** El velo de fábrica sobre tu fondo de pantalla (el de siempre) y lo más que se puede cerrar. */
const val DEFAULT_WALLPAPER_DIM = 0.4f
const val MAX_WALLPAPER_DIM = 0.6f

/**
 * Lo que [Preferences.adoptWidgetApps] toma de los widgets, recorridos del acomodo más nuevo al más viejo: la primera app
 * de un Android Auto / CarPlay y de un Teléfono, y el aspecto del primer Mapa (sin el «detail» de antes; null si es el
 * de fábrica). [visit] da los datos nuevos de la pieza (null = igual).
 */
internal class WidgetAdoption {
    var projection: String? = null
        private set
    var phone: String? = null
        private set
    var mapLook: String? = null
        private set
    private var sawMap = false

    fun visit(t: Tile): String? {
        if (t.type == TileTypes.MAP) {
            if (!sawMap) mapLook = MapLook.parse(t.data).encode().ifEmpty { null }
            sawMap = true
            return null
        }
        val own = appKeyOf(t.data) ?: return null
        when (t.type) {
            TileTypes.PROJECTION -> projection = projection ?: own
            TileTypes.PHONE -> phone = phone ?: own
            else -> return null
        }
        return withAppKey(t.data, null)
    }
}

/** [json] con cada `layout` (de cualquier página guardada adentro) con el Reloj y el Volumen sin tarjeta; si no se entiende, igual. */
internal fun bareLayouts(json: String): String = runCatching {
    fun walk(v: Any?) {
        when (v) {
            is org.json.JSONObject -> for (k in v.keys().asSequence().toList()) {
                val x = v.get(k)
                if (k == "layout" && x is String) v.put(k, bareClockAndVolume(x)) else walk(x)
            }
            is org.json.JSONArray -> for (i in 0 until v.length()) walk(v.get(i))
        }
    }
    org.json.JSONTokener(json).nextValue().also(::walk).toString()
}.getOrDefault(json)
