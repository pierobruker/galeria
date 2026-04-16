package com.example.galeria
import Producto
import android.os.Bundle
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var productoAdapter: ProductoAdapter
    private val productos = listOf(
        Producto("Americana", 10, 50.0, R.drawable.americana),
        Producto("Mozzarella", 8, 60.0, R.drawable.mozzarella),
        Producto("Pepperoni", 12, 65.0, R.drawable.pepperoni),
        Producto("Vegetariana", 15, 55.0, R.drawable.vegetariana),
        Producto("Hawaiana", 20, 70.0, R.drawable.hawaiana),
        Producto("Super Margarita", 5, 45.0, R.drawable.supermargarita),
        Producto("Continentalle", 7, 50.0, R.drawable.continentalle),
        Producto("Española", 3, 80.0, R.drawable.espanola)
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)
        productoAdapter = ProductoAdapter(productos)
        recyclerView.adapter = productoAdapter
    }
}