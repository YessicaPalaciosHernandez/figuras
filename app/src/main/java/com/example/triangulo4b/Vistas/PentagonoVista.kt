package com.example.triangulo4b.Vistas

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.triangulo4b.Contratos.ContratoPentagono
import com.example.triangulo4b.Presentadores.PentagonoPresentador
import com.example.triangulo4b.R

class PentagonoVista : AppCompatActivity(), ContratoPentagono.Vista {

    //declaramos a txtrespara poder usarlo
    private lateinit var txvRes: TextView
    //declaramos el presentador que vamos a ocupar en la vista
    private lateinit var presentador: ContratoPentagono.Presentador

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_pentagono_main)

        //inicializamos los componentes que vamos a utilizar
        val txtLado = findViewById<EditText>(R.id.edtLado)
        val btnArea = findViewById<Button>(R.id.btnArea)
        val btnPerimetro = findViewById<Button>(R.id.btnPerimetro)
        val btnRegresar = findViewById<Button>(R.id.btnRegresar)
        txvRes = findViewById<TextView>(R.id.txvRes)

        //inicializamos al presentador
        presentador = PentagonoPresentador(this)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        btnArea.setOnClickListener {
            val lado = txtLado.text.toString().toFloat()
            presentador.area(lado)
        }

        btnPerimetro.setOnClickListener {
            val lado = txtLado.text.toString().toFloat()
            presentador.perimetro(lado)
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