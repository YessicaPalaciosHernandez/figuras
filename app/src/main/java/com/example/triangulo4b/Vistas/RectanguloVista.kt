package com.example.triangulo4b.Vistas

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.triangulo4b.Contratos.ContratoRectangulo
import com.example.triangulo4b.Presentadores.RectanguloPresentador
import com.example.triangulo4b.R

class RectanguloVista : AppCompatActivity(), ContratoRectangulo.Vista {

    //declaramos a txtrespara poder usarlo
    private lateinit var txvRes: TextView
    //declaramos el presentador que vamos a ocupar en la vista
    private lateinit var presentador: ContratoRectangulo.Presentador

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_rectangulo_main)

        //inicializamos los componentes que vamos a utilizar
        val txtBase = findViewById<EditText>(R.id.edtBase)
        val txtAltura = findViewById<EditText>(R.id.edtAltura)
        val btnArea = findViewById<Button>(R.id.btnArea)
        val btnPerimetro = findViewById<Button>(R.id.btnPerimetro)
        val btnRegresar = findViewById<Button>(R.id.btnRegresar)
        txvRes = findViewById<TextView>(R.id.txvRes)

        //inicializamos al presentador
        presentador = RectanguloPresentador(this)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        btnArea.setOnClickListener {
            val base = txtBase.text.toString().toFloat()
            val altura = txtAltura.text.toString().toFloat()
            presentador.area(base, altura)
        }

        btnPerimetro.setOnClickListener {
            val base = txtBase.text.toString().toFloat()
            val altura = txtAltura.text.toString().toFloat()
            presentador.perimetro(base, altura)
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