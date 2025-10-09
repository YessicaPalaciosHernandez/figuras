package com.example.triangulo4b.Modelos

import com.example.triangulo4b.Contratos.ContratoPentagono
import kotlin.math.tan
import kotlin.math.PI

class PentagonoModelo: ContratoPentagono.Modelo {
    override fun area(lado: Float): Float {
        val apotema = apotema(lado)
        val perimetro = perimetro(lado)
        return (perimetro * apotema) / 2
    }

    override fun perimetro(lado: Float): Float {
        return 5 * lado
    }

    override fun apotema(lado: Float): Float {
        return (lado / (2 * tan(PI / 5))).toFloat()
    }

    override fun valida(lado: Float): Boolean {
        if(lado > 0)
            return true
        else
            return false
    }
}