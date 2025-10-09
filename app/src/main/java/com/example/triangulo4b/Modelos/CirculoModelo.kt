package com.example.triangulo4b.Modelos

import com.example.triangulo4b.Contratos.ContratoCirculo
import kotlin.math.PI

class CirculoModelo: ContratoCirculo.Modelo {
    override fun area(radio: Float): Float {
        return (PI * radio * radio).toFloat()
    }

    override fun perimetro(radio: Float): Float {
        return (2 * PI * radio).toFloat()
    }

    override fun valida(radio: Float): Boolean {
        if(radio > 0)
            return true
        else
            return false
    }
}