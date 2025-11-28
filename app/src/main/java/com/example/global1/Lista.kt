package com.example.global1

import android.R.attr.data
import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.EditText
import android.widget.ListView
import android.widget.Spinner
import android.widget.SpinnerAdapter
import android.widget.Toast
import androidx.appcompat.widget.Toolbar
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.recylerview.data.ItemViewModel

class Lista : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_lista)
        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        toolbar.setTitle(R.string.app_name)
        setSupportActionBar(toolbar)
        val productos = intent.getStringExtra(MainActivity.KEY_PRODUCTO) ?: ""
        val categorias = intent.getStringExtra(MainActivity.KEY_CATEGORIA) ?: ""
        val data = generarLista(
            "Producto: $productos",
            "Categoria: $categorias"
        )

        val recyclerView: RecyclerView = findViewById(R.id.recyclerview)
        recyclerView.layoutManager = LinearLayoutManager(this)

        val adapter = DataAdapter(data)
        recyclerView.adapter = adapter



    }


    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        super.onCreateOptionsMenu(menu)
        if(menu!=null) {

            for ((index, valor) in MenuToolbar.MENUS.withIndex()) {
                menu.add(Menu.NONE, index , Menu.NONE, valor)
            }
        }
        return true;
    }

    fun volver(){
        val intent = Intent(this, MainActivity::class.java)
        startActivity(intent)
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if(item.toString() == getString(R.string.MENU_OPC_VOLVER)){
            volver();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    fun generarLista(producto: String, categoria: String): ArrayList<ItemViewModel> {
        val lista = ArrayList<ItemViewModel>()
        // Primer item con datos
        lista.add(ItemViewModel(android.R.drawable.arrow_up_float, producto, categoria))
        // Puedes añadir más elementos vacíos si quieres
        for (i in 1..19) {
            lista.add(ItemViewModel(android.R.drawable.arrow_up_float, "", ""))
        }
        return lista
    }



}


