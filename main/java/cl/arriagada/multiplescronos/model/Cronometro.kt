package cl.arriagada.multiplescronos.model

import android.graphics.Color
import java.util.concurrent.atomic.AtomicBoolean



class Cronometro(private val nombre: String,
                          val color: Int = Color.LTGRAY) {
    private var tiempoInicial: Long = 0L
    private var estaCorriendo = AtomicBoolean(false)
    private var hilo: Thread? = null


    fun iniciar() {
        if (estaCorriendo.get()) {
            println("El Cronometro '$nombre' corriendo..")
            return
        }
        estaCorriendo.set(true)
        tiempoInicial = System.currentTimeMillis()

        hilo = Thread {
            while (estaCorriendo.get()) {
                val tiempoTranscurrido = System.currentTimeMillis() - tiempoInicial
                val horas = tiempoTranscurrido / 3600000
                val minutos = (tiempoTranscurrido % 3600000) / 60000
                val segundos = (tiempoTranscurrido % 60000) / 1000

                val tiempoFormateado = String.format("%02d:%02d:%02d", horas, minutos, segundos)

                // Usamos el nombre para identificar qué cronómetro está corriendo
                print("\r[$nombre] Tiempo: $tiempoFormateado")
                Thread.sleep(1000)
            }
        }
    }

    fun detener() {
        if (!estaCorriendo.get()) {
            println("\nel cronometro '$nombre' no esta corriendo")
            return
        }
        estaCorriendo.set(false)
        println("\nEl cronometro '$nombre' se ha detenido")
    }
}

