package com.example.triangulo4b.Presentadores

import com.example.triangulo4b.Contratos.ContratoPentagono
import com.example.triangulo4b.Modelos.PentagonoModelo

class PentagonoPresentador(private val vista: ContratoPentagono.Vista): ContratoPentagono.Presentador {

    private val modelo: ContratoPentagono.Modelo = PentagonoModelo()

    override fun area(lado: Float) {
        if(modelo.valida(lado) == true){
            val a = modelo.area(lado)
            vista.showArea(a)
        }else
            vista.showError("Datos no validos")
    }

    override fun perimetro(lado: Float) {
        if(modelo.valida(lado)){
            val p = modelo.perimetro(lado)
            vista.showPerimetro(p)
        }else{
            vista.showError("Datos no validos")
        }
    }
}