package com.example.triangulo4b.Presentadores

import com.example.triangulo4b.Contratos.ContratoCirculo
import com.example.triangulo4b.Modelos.CirculoModelo

class CirculoPresentador(private val vista: ContratoCirculo.Vista): ContratoCirculo.Presentador {

    private val modelo: ContratoCirculo.Modelo = CirculoModelo()

    override fun area(radio: Float) {
        if(modelo.valida(radio) == true){
            val a = modelo.area(radio)
            vista.showArea(a)
        }else
            vista.showError("Datos no validos")
    }

    override fun perimetro(radio: Float) {
        if(modelo.valida(radio)){
            val p = modelo.perimetro(radio)
            vista.showPerimetro(p)
        }else{
            vista.showError("Datos no validos")
        }
    }
}