package com.example.global1

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    companion object{
        const val KEY_PRODUCTO ="key_producto"
        const val KEY_CATEGORIA ="key_categoria"
    }
    private lateinit var boton_guardar: Button
    private lateinit var boton_listar: Button
    private lateinit var producto: EditText
    private lateinit var categoria: Spinner



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        producto = findViewById(R.id.Nombre_Producto);
        categoria = findViewById(R.id.Categoria);
        boton_listar = findViewById(R.id.btnListar)
        boton_guardar = findViewById(R.id.btnGuardar)
        categoria.adapter = getAdapter()

        boton_listar.setOnClickListener {
            val intent = Intent(this, Lista::class.java)
            enviarDatos(intent,producto,categoria)
            startActivity(intent)
        }

        leer(KEY_PRODUCTO,producto)
        leer(KEY_CATEGORIA,categoria)
        boton_guardar.setOnClickListener {
            guardar(KEY_PRODUCTO,producto)
            guardar(KEY_CATEGORIA,categoria)

        }

        }
    fun getAdapter(): ArrayAdapter<String> {
        val ciudades = arrayOf("Fruta", "Carne", "Pescado")
        val adapter = ArrayAdapter(this,android.R.layout.simple_spinner_item,ciudades)
        return adapter;
    }
    private fun enviarDatos(intent: Intent, producto: EditText, categoria: Spinner) {
        intent.putExtra(KEY_PRODUCTO, producto.text.toString())
        intent.putExtra(KEY_CATEGORIA, categoria.selectedItem.toString())
    }

    private fun guardar(clave: String, campo: Any) {
        val sharedPref = getPreferences(MODE_PRIVATE)
        val valor = when (campo) {
            is EditText -> campo.text.toString()
            is Spinner -> campo.selectedItem.toString()
            else -> throw IllegalArgumentException("Tipo de campo no soportado")
        }
        sharedPref.edit().putString(clave, valor).apply()
    }
    private fun leer(clave: String, campo: Any) {
        val sharedPref = getPreferences(MODE_PRIVATE)
        val valor = sharedPref.getString(clave, "")

        when (campo) {
            is EditText -> campo.setText(valor)
            is Spinner -> {
                val adapter = campo.adapter
                for (i in 0 until adapter.count) {
                    if (adapter.getItem(i).toString() == valor) {
                        campo.setSelection(i)
                        break
                    }
                }
            }
            else -> throw IllegalArgumentException("Tipo de campo no soportado")
        }
    }
    }
