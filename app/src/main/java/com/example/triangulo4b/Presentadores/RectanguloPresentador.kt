package com.example.triangulo4b.Presentadores

import com.example.triangulo4b.Contratos.ContratoRectangulo
import com.example.triangulo4b.Modelos.RectanguloModelo

class RectanguloPresentador(private val vista: ContratoRectangulo.Vista): ContratoRectangulo.Presentador {

    private val modelo: ContratoRectangulo.Modelo = RectanguloModelo()

    override fun area(base: Float, altura: Float) {
        if(modelo.valida(base, altura) == true){
            val a = modelo.area(base, altura)
            vista.showArea(a)
        }else
            vista.showError("Datos no validos")
    }

    override fun perimetro(base: Float, altura: Float) {
        if(modelo.valida(base, altura)){
            val p = modelo.perimetro(base, altura)
            vista.showPerimetro(p)
        }else{
            vista.showError("Datos no validos")
        }
    }

}