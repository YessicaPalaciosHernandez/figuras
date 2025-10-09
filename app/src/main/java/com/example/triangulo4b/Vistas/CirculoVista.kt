package com.example.triangulo4b.Vistas

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.triangulo4b.Contratos.ContratoCirculo
import com.example.triangulo4b.Presentadores.CirculoPresentador
import com.example.triangulo4b.R

class CirculoVista : AppCompatActivity(), ContratoCirculo.Vista {

    //declaramos a txtrespara poder usarlo
    private lateinit var txvRes: TextView
    //declaramos el presentador que vamos a ocupar en la vista
    private lateinit var presentador: ContratoCirculo.Presentador

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_circulo_main)

        //inicializamos los componentes que vamos a utilizar
        val txtRadio = findViewById<EditText>(R.id.edtRadio)
        val btnArea = findViewById<Button>(R.id.btnArea)
        val btnPerimetro = findViewById<Button>(R.id.btnPerimetro)
        txvRes = findViewById<TextView>(R.id.txvRes)
        val btnRegresar = findViewById<Button>(R.id.btnRegresar)


        //inicializamos al presentador
        presentador = CirculoPresentador(this)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        btnArea.setOnClickListener {
            val radio = txtRadio.text.toString().toFloat()
            presentador.area(radio)
        }

        btnPerimetro.setOnClickListener {
            val radio = txtRadio.text.toString().toFloat()
            presentador.perimetro(radio)
        }

        btnRegresar.setOnClickListener {
            finish()
        }
    }

    override fun showArea(area: Float) {
        txvRes.text = "El area es : ${area}"
    }

    override fun showPerimetro(perimetro: Float) {
        txvRes.text = "El perimetro es : ${perimetro}"
    }

    override fun showError(msg: String) {
        txvRes.text = msg
    }
}