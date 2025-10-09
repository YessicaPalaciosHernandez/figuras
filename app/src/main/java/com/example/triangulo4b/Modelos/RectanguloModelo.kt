package com.example.triangulo4b.Modelos

import com.example.triangulo4b.Contratos.ContratoRectangulo
import kotlin.math.sqrt

class RectanguloModelo: ContratoRectangulo.Modelo{
    override fun area(base: Float, altura: Float): Float {
        return base * altura
    }

    override fun perimetro(base: Float, altura: Float): Float {
        return 2 * (base + altura)
    }

    override fun valida(base: Float, altura: Float): Boolean {
        if(base > 0 && altura > 0)
            return true
        else
            return false
    }
}