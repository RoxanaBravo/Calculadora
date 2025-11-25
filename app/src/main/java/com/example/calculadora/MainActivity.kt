package com.example.calculadora

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    // 0-> nada  1-> suma  2-> resta  3-> Multiplicacion  4 -> division
    var oper: Int = 0
    var numero1: Double = 0.0
    lateinit var tv_num1: TextView
    lateinit var tv_num2: TextView


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets

        }
        tv_num1 = findViewById(R.id.tv_num1)
        tv_num2 = findViewById(R.id.tv_num2)
        val botonIgual: Button = findViewById(R.id.botonIgual)
        val botonBorrar: Button = findViewById(R.id.botonBorrar)

        botonIgual.setOnClickListener {
            if (tv_num1.text.isEmpty()) return@setOnClickListener

            val num2 = tv_num1.text.toString().toDouble()
            var res = 0.0

            when (oper) {
                1 -> res = numero1 + num2
                2 -> res = numero1 - num2
                3 -> res = numero1 * num2
                4 -> res = numero1 / num2
            }

            tv_num1.text = res.toString()
            tv_num2.text = ""
            oper = 0
        }

        botonBorrar.setOnClickListener {
            tv_num1.setText("")
            tv_num2.setText("")
            oper = 0
        }

    }

    fun touch(view: View) {
        // val total_num1: TextView = findViewById(R.id.total_num1)
        var num1: String = tv_num1.text.toString()

        when (view.id) {
            R.id.boton0 -> tv_num1.setText(num1 + "0")
            R.id.boton1 -> tv_num1.setText(num1 + "1")
            R.id.boton2 -> tv_num1.setText(num1 + "2")
            R.id.boton3 -> tv_num1.setText(num1 + "3")
            R.id.boton4 -> tv_num1.setText(num1 + "4")
            R.id.boton5 -> tv_num1.setText(num1 + "5")
            R.id.boton6 -> tv_num1.setText(num1 + "6")
            R.id.boton7 -> tv_num1.setText(num1 + "7")
            R.id.boton8 -> tv_num1.setText(num1 + "8")
            R.id.boton9 -> tv_num1.setText(num1 + "9")
            R.id.botonPunto -> tv_num1.setText(num1 + ".")

        }
    }

    //funcion para las operaciones basicas

    fun operacion(view: View) {
        var num1 = tv_num1.text.toString()

        if (num1.isEmpty()) return   // evita crash

        numero1 = num1.toDouble()
        tv_num1.text = ""            // aquí escribirás el número2

        when (view.id) {
            R.id.botonSuma -> {
                tv_num2.text = "$num1 +"
                oper = 1
            }
            R.id.botonResta -> {
                tv_num2.text = "$num1 -"
                oper = 2
            }
            R.id.botonMulti -> {
                tv_num2.text = "$num1 *"
                oper = 3
            }
            R.id.botonDivi -> {
                tv_num2.text = "$num1 /"
                oper = 4
            }
        }
    }
    //funcion para las operaciones cientificas

    fun operacionCientifica(view: View) {
        val texto = tv_num1.text.toString()
        if (texto.isEmpty()) return

        val num = texto.toDoubleOrNull() ?: return
        var resultado = num

        when (view.id) {
            R.id.botonSin -> resultado = kotlin.math.sin(Math.toRadians(num))
            R.id.botonCos -> resultado = kotlin.math.cos(Math.toRadians(num))
            R.id.botonTan -> resultado = kotlin.math.tan(Math.toRadians(num))
            R.id.botonSqrt -> resultado = kotlin.math.sqrt(num)
            R.id.botonPow2 -> resultado = num * num
        }

        tv_num1.text = resultado.toString()
        tv_num2.text = ""
        oper = 0
    }

}