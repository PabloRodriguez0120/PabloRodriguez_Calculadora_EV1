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
import com.google.android.material.snackbar.Snackbar
import kotlin.math.* //importamos libreria de funciones matemáticas

class SecondActivity : AppCompatActivity() {

    // Variables globales para la operación
    var numero1: Double = 0.0
    var operacion: Int = 0 // 0->nada, 1->suma, 2->resta, 3->multiplicar, 4->división, 5-> porciento, 6-> raiz cuadrada, 7-> coseno, 8-> seno, 9-> tangente

    // TextViews de la pantalla
    lateinit var tv_num1: TextView
    lateinit var tv_num2: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_second)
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
        val btnNormal: Button = findViewById(R.id.btn_calcNormal)
        val btnRaiz: Button = findViewById(R.id.btn_raiz)
        val btnCoseno: Button = findViewById(R.id.btn_coseno)
        val btnSeno: Button = findViewById(R.id.btn_seno)
        val btnTang: Button = findViewById(R.id.btn_tangente)

        // Lógica del botón igual -> el que realiza las operaciones
        btnIgual.setOnClickListener {
            val texto = tv_num2.text.toString().replace(',', '.') // Convertimos coma a punto
            val numero2: Double

            // Intentamos convertir el texto a número, si falla mostramos un Toast(mensaje en pantalla)
            try {
                numero2 = texto.toDouble()
            } catch (e: NumberFormatException) {
                Snackbar.make(tv_num2, "Introduce un número válido", Snackbar.LENGTH_SHORT).show() //TOAST es un mensaje (aviso) que se muestra en la app
                return@setOnClickListener
            }

            // Calculamos el resultado según la operación, con la itineración
            val result: Double = when (operacion) {
                1 -> numero1 + numero2 //suma
                2 -> numero1 - numero2 //resta
                3 -> numero1 * numero2//multiplicacion
                //contemplamos la imposibilidad de dividir sobre 0
                4 -> {//division
                    if (numero2 == 0.0) {
                        Snackbar.make(tv_num2, "No se puede dividir entre 0", Toast.LENGTH_SHORT).show()
                        return@setOnClickListener
                    } else {
                        numero1 / numero2
                    }
                }
                5 -> (numero1*numero2/100) //porcentaje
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
        // Logíca del boton para el cambio a calculadora normal
        btnNormal.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }
        //logica para funciones necesarias un solo numero, en este caso, la raiz
        btnRaiz.setOnClickListener {
            val num = tv_num2.text.toString().replace(',', '.').toDoubleOrNull()
            if (num != null) {
                if (num >= 0) {
                    val resultado = sqrt(num)
                    tv_num1.text = String.format("%.3f", resultado) // redondeamos el resultado a 3 decimales
                    tv_num2.text =""
                } else {
                    Snackbar.make(tv_num2, "Número inválido para raíz", Toast.LENGTH_SHORT).show()
                }
            }
        }
        //Lógica para coseno
        btnCoseno.setOnClickListener {
            val num = tv_num2.text.toString().replace(',', '.').toDoubleOrNull()
            if (num != null) {
                val radianes =
                    num * (PI / 180) //conversión del numero introducido (entendemos en grados) a radianes -> unidad matemática para trabajar con seno, coseno... etc
                //Formateamos el resultado a 3 decimales
                val resultado = cos(radianes)
                tv_num1.text = String.format(
                    "%.3f",
                    resultado
                ) //siempre pasamos a "string" ya que es el unico valor que acepta el textView
                tv_num2.text = ""
            }
        }
        //Logica para el seno de un numero
        btnSeno.setOnClickListener {
            val num = tv_num2.text.toString().replace(',', '.').toDoubleOrNull()
            if (num != null){
                val radianes = num*(PI / 180)
                val resultado = sin(radianes)
                tv_num1.text = String.format("%.3f", resultado) //implementalos la libreria math de kotlin
                tv_num2.text =""
            }
        }
        btnTang.setOnClickListener {
            val num = tv_num2.text.toString().replace(',','.').toDoubleOrNull()
            if (num != null){
                val radianes = num*(PI / 180)
                val resultado = tan(radianes)
                tv_num1.text = String.format("%.3f", resultado)
                tv_num2.text = ""
            }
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
            Snackbar.make(tv_num2, "Introduce un número válido antes de operar", Toast.LENGTH_SHORT).show()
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
            R.id.btn_porcentaje ->{
                tv_num1.text = texto + "%"
                operacion = 5
            }
        }
    }
}
