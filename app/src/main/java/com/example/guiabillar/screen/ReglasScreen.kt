package com.example.guiabillar.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.draw.clip

@Composable
fun ReglasScreen() {
    val scrollState = rememberScrollState()

    Scaffold(
        containerColor = Color(0xFFF1F1F1)
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .verticalScroll(scrollState)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFF356859))
                    .padding(vertical = 24.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Modos de Juego",
                    color = Color.White,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Column(modifier = Modifier.padding(16.dp)) {
                listaModosDeJuego().forEach { modo ->
                    var expandido by remember { mutableStateOf(false) }

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp)
                            .clip(RoundedCornerShape(16.dp))
                            .clickable { expandido = !expandido },
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = modo.nombre,
                                    fontSize = 20.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = Color(0xFF1F1F1F),
                                    modifier = Modifier.weight(1f),
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Icon(
                                    imageVector = if (expandido) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                                    contentDescription = if (expandido) "Colapsar" else "Expandir",
                                    tint = Color(0xFF356859)
                                )
                            }

                            if (expandido) {
                                Spacer(modifier = Modifier.height(12.dp))
                                Text(
                                    text = modo.descripcion,
                                    color = Color(0xFF333333),
                                    fontSize = 16.sp,
                                    lineHeight = 22.sp,
                                    textAlign = TextAlign.Start
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

data class ModoDeJuego(val nombre: String, val descripcion: String)

fun listaModosDeJuego(): List<ModoDeJuego> {
    return listOf(
        ModoDeJuego("Bola 8 ", """🎯 OBJETIVO DEL JUEGO
Meter todas las bolas de tu grupo (lisas o rayadas) y finalmente la bola 8 en una tronera anunciada, sin cometer faltas.

🧩 DESCRIPCIÓN GENERAL
- Se juega con 16 bolas: una blanca (cue ball), 7 lisas (1–7), 7 rayadas (9–15) y la bola 8 (negra).
- Dos jugadores: uno será de bolas lisas y otro de rayadas.
- El grupo se asigna después del rompimiento, según la primera bola embocada legalmente.
- La bola 8 no pertenece a ningún grupo. Solo se puede embocar al final.

🏁 INICIO – ROMPIMIENTO
- Las bolas se colocan en forma de triángulo con la bola 8 en el centro.
- El jugador que rompe debe lograr que:
  • Al menos 4 bolas numeradas toquen banda, o
  • Se embocque al menos una bola.
- Si no lo logra, se considera rompimiento ilegal.

✅ CÓMO SE JUEGA
- Si durante el rompimiento se emboca una bola, ese jugador continúa.
- El grupo de bolas se asigna después de que un jugador emboca una bola legalmente después del rompimiento.
- El jugador solo puede embocar las bolas de su grupo.
- Cuando ha metido todas sus bolas, debe anunciar la tronera donde embocará la bola 8.
- Si la emboca correctamente en la tronera anunciada sin cometer falta: gana.

❌ FALTAS QUE DEBES EVITAR
- Embocar la bola blanca: el turno pasa y el oponente tiene bola en mano.
- No golpear primero una bola de tu grupo.
- No hacer que al menos una bola toque banda después del contacto.
- Embocar la bola 8 antes de eliminar todas tus bolas: pierdes automáticamente.
- Embocar la bola 8 en una tronera distinta a la anunciada: pierdes el juego.
- Sacar cualquier bola fuera de la mesa.

🕹️ OTRAS SITUACIONES IMPORTANTES
- Si se embocan bolas de ambos grupos en el rompimiento, el grupo se asigna en el siguiente tiro legal.
- Si la bola 8 se mete en el rompimiento:
  • Sin falta: se vuelve a colocar y el jugador continúa.
  • Con falta: pierdes el juego.
- No es necesario anunciar todas las bolas, solo la 8.
- Si se embocan bolas del grupo contrario sin cometer falta, el turno finaliza pero no se pierde el juego.

🏆 CONDICIONES PARA GANAR
- Meter todas tus bolas y luego la bola 8 legalmente en la tronera anunciada.
- Si el oponente comete una falta grave (por ejemplo, meter la bola 8 antes de tiempo), tú ganas automáticamente.

💡 CONSEJOS
- Aprende a controlar la fuerza del tiro para posicionarte bien.
- Practica anunciar y ejecutar la bola 8.
- Evita tiros agresivos sin propósito, cuida la precisión.

¡Es el modo más clásico y competitivo del billar!
"""),

        ModoDeJuego("Bola 9", """🎯 OBJETIVO
Embocar la bola número 9 legalmente, golpeando primero la bola más baja en la mesa.

✅ CÓMO SE JUEGA
- Se juega con bolas del 1 al 9 y la blanca.
- Siempre debes tocar primero la bola de menor número.
- Puedes ganar en cualquier momento si embocas la 9 legalmente.
- Las combinaciones están permitidas mientras toques primero la bola más baja.

❌ FALTAS
- No tocar la bola más baja primero.
- Embocar la 9 sin tocar la correcta.
- No tocar ninguna banda.
- Embocar la blanca.

💡 CONSEJO
Planea jugadas estratégicas que te posicionen para un combo hacia la 9.
"""),

        ModoDeJuego("Carambola", """🎯 OBJETIVO
Con tu bola (blanca o amarilla), tocar las otras dos bolas en una misma jugada.

✅ CÓMO SE JUEGA
- Se juega con 3 bolas: blanca, amarilla y roja.
- Cada jugador tiene su propia bola.
- Para anotar, debes hacer contacto con ambas bolas objetivo en una misma jugada.
- En la modalidad de 3 bandas, la bola debe tocar al menos 3 bandas antes de tocar la última bola.

❌ FALTAS
- No tocar ambas bolas.
- No cumplir con las bandas requeridas.
- Dobles contactos ilegales.

💡 CONSEJO
Usa efectos y control milimétrico. Practica precisión.
"""),

        ModoDeJuego("Pool Americano", """🎯 OBJETIVO
Embocar todas las bolas de tu grupo (lisas o rayadas) y luego la bola 8.

✅ CÓMO SE JUEGA
- Las reglas son similares a Bola 8, pero menos estrictas.
- El grupo se asigna por la primera bola embocada legalmente.
- No es necesario anunciar la tronera en todas las versiones.

❌ FALTAS
- Embocar la bola 8 antes de tiempo.
- Tocar bola incorrecta.
- No tocar banda.

💡 CONSEJO
Úsalo para juegos rápidos entre amigos. Acuerda bien las reglas antes.
"""),

        ModoDeJuego("Snooker", """🎯 OBJETIVO
Hacer más puntos que el rival, embocando bolas en el orden correcto.

✅ CÓMO SE JUEGA
- Se juega con 15 bolas rojas y 6 de color (amarilla, verde, marrón, azul, rosa y negra).
- Se alterna entre una roja y una de color.
- Las de color vuelven a la mesa hasta que ya no quedan rojas.

❌ FALTAS
- No tocar la bola objetivo.
- No tocar banda.
- Embocar la blanca o bola incorrecta.

💡 CONSEJO
Es el juego más técnico. Requiere planificación y control extremo.
"""),

        ModoDeJuego("Billar Francés", """🎯 OBJETIVO
Hacer carambolas sin troneras.

✅ CÓMO SE JUEGA
- Solo hay 3 bolas: blanca, amarilla, roja.
- Golpea tu bola para tocar las otras dos en una jugada.
- Variantes: libre, 1 banda, 3 bandas.

❌ FALTAS
- No tocar ambas bolas.
- No cumplir bandas (en variantes).
- Golpes dobles.

💡 CONSEJO
Perfecto para desarrollar técnica y control sin distracciones.
"""),

        ModoDeJuego("Cutthroat (3 jugadores)", """🎯 OBJETIVO
Ser el último jugador con bolas en la mesa.

✅ CÓMO SE JUEGA
- Se usa el set completo (15 bolas).
- Cada jugador tiene asignadas 5 bolas:
  • Jugador 1: 1–5
  • Jugador 2: 6–10
  • Jugador 3: 11–15
- Puedes embocar las bolas de los oponentes.

❌ FALTAS
- Embocar tus propias bolas.
- No tocar una bola válida.
- Embocar la blanca.

💡 CONSEJO
Es altamente estratégico. Observa el juego y decide a quién atacar primero.
""")
    )
}
