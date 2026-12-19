package cl.nexus.avian.core.common

import android.content.Context
import android.content.SharedPreferences
import kotlinx.coroutines.flow.MutableStateFlow

/** Ajustes guardados en el celular: dedicatoria editable y récord de la trivia. */
object Settings {
    private var prefs: SharedPreferences? = null
    val para = MutableStateFlow(Dedicatoria.PARA)
    val de = MutableStateFlow(Dedicatoria.DE)
    val mensaje = MutableStateFlow(Dedicatoria.MENSAJE)

    fun init(ctx: Context) {
        if (prefs != null) return
        val p = ctx.applicationContext.getSharedPreferences("avian_settings", Context.MODE_PRIVATE)
        prefs = p
        para.value = p.getString("para", Dedicatoria.PARA) ?: ""
        de.value = p.getString("de", Dedicatoria.DE) ?: ""
        mensaje.value = p.getString("mensaje", Dedicatoria.MENSAJE) ?: ""
    }

    fun saveDedication(p: String, d: String, m: String) {
        para.value = p.trim(); de.value = d.trim(); mensaje.value = m.trim()
        prefs?.edit()?.putString("para", para.value)?.putString("de", de.value)
            ?.putString("mensaje", mensaje.value)?.apply()
    }

    /** Guarda el puntaje si supera el récord y devuelve el mejor puntaje. */
    fun submitScore(score: Int): Int {
        val p = prefs ?: return score
        val best = maxOf(score, p.getInt("best", 0))
        p.edit().putInt("best", best).apply()
        return best
    }
}
