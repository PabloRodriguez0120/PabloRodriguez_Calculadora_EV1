package com.example.pablorodriguez_calculadora_ev1

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    // Variables globales para la operación
    var numero1: Double = 0.0
    var operacion: Int = 0 // 0->nada, 1->suma, 2->resta, 3->multiplicar, 4->división

    // TextViews de la pantalla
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

        // Inicializamos los TextViews
        tv_num1 = findViewById(R.id.tv_Num1)
        tv_num2 = findViewById(R.id.tv_Num2)

        // Botones de borrar e igual
        val btnBorrar: Button = findViewById(R.id.btn_borrar)//con el find buscamos en el layout el objeto y lo devuelve para poder trabajar con el
        val btnIgual: Button = findViewById(R.id.btn_igual)
        val btnCientifica: Button = findViewById(R.id.btn_científica)
       // val btnNormal: Button = findViewById(R.id.btn_calcNormal)

        // Lógica del botón igual -> el que realiza las operaciones
        btnIgual.setOnClickListener {
            val texto = tv_num2.text.toString().replace(',', '.') // Convertimos coma a punto
            val numero2: Double

            // Intentamos convertir el texto a número, si falla mostramos un Toast(mensaje en pantalla)
            try {
                numero2 = texto.toDouble()
            } catch (e: NumberFormatException) {
                Toast.makeText(this, "Introduce un número válido", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Calculamos el resultado según la operación, con la itineración
            val result: Double = when (operacion) {
                1 -> numero1 + numero2
                2 -> numero1 - numero2
                3 -> numero1 * numero2
                //contemplamos la imposibilidad de dividir sobre 0
                4 -> {
                    if (numero2 == 0.0) {
                        Toast.makeText(this, "No se puede dividir entre 0", Toast.LENGTH_SHORT).show()
                        return@setOnClickListener
                    } else {
                        numero1 / numero2
                    }
                }
                else -> numero2 // Si no hay operación, devolvemos el mismo número
            }

            // Mostramos el resultado y limpiamos la operación anterior
            tv_num1.text = result.toString()
            tv_num2.text = ""
            operacion = 0 // Reiniciamos operación
        }

        // Lógica del botón "Borrar"
        btnBorrar.setOnClickListener {
            tv_num1.text = ""
            tv_num2.text = ""
            numero1 = 0.0
            operacion = 0
        }
        // Logíca del boton para el cambio a calculadora cientifica
        btnCientifica?.setOnClickListener {
            val intent = Intent(this, SecondActivity::class.java)
            startActivity(intent)
        }
    }

    // Función para pulsar números y la coma
    fun pulsarNumero(view: View) {
        var num2: String = tv_num2.text.toString()
        when (view.id) {
            R.id.btn_num0 -> tv_num2.text = num2 + "0"
            R.id.btn_num1 -> tv_num2.text = num2 + "1"
            R.id.btn_num2 -> tv_num2.text = num2 + "2"
            R.id.btn_num3 -> tv_num2.text = num2 + "3"
            R.id.btn_num4 -> tv_num2.text = num2 + "4"
            R.id.btn_num5 -> tv_num2.text = num2 + "5"
            R.id.btn_num6 -> tv_num2.text = num2 + "6"
            R.id.btn_num7 -> tv_num2.text = num2 + "7"
            R.id.btn_num8 -> tv_num2.text = num2 + "8"
            R.id.btn_num9 -> tv_num2.text = num2 + "9"
            R.id.btn_coma -> {
                // Añadimos solo una coma/punto por número
                if (!num2.contains(".")) {
                    tv_num2.text = num2 + "."
                }
            }
        }
    }

    // Función para seleccionar operación
    fun cambioTextView(view: View) {
        val texto = tv_num2.text.toString().replace(',', '.')
        // Intentamos convertir el número actual
        try {
            numero1 = texto.toDouble()
        } catch (e: NumberFormatException) {
            Toast.makeText(this, "Introduce un número válido antes de operar", Toast.LENGTH_SHORT).show()
            return
        }

        // Guardamos el numero y limpiamos tv_num2
        tv_num2.text = ""

        // Dependiendo del botón pulsado, seleccionamos la operación
        when (view.id) {
            R.id.btn_sumar -> {
                tv_num1.text = texto + "+"
                operacion = 1
            }
            R.id.btn_restar -> {
                tv_num1.text = texto + "-"
                operacion = 2
            }
            R.id.btn_multiplicar -> {
                tv_num1.text = texto + "x"
                operacion = 3
            }
            R.id.btn_dividir -> {
                tv_num1.text = texto + "/"
                operacion = 4
            }
        }
    }
}
