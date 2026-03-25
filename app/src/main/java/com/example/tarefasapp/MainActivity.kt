package com.example.tarefasapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {

    private lateinit var adapter: ProductAdapter
    private val allProducts = listOf(
        // Eletrônicos
        Product("Smartphone", 1999.90, "https://images.unsplash.com/photo-1511707171634-5f897ff02aa9?w=500", "Eletrônicos"),
        Product("Notebook", 3500.00, "https://images.unsplash.com/photo-1496181133206-80ce9b88a853?w=500", "Eletrônicos"),
        Product("Fone de Ouvido", 150.00, "https://images.unsplash.com/photo-1505740420928-5e560c06d30e?w=500", "Eletrônicos"),
        
        // Roupas
        Product("Camiseta", 59.90, "https://images.unsplash.com/photo-1521572267360-ee0c2909d518?w=500", "Roupas"),
        Product("Calça Jeans", 120.00, "https://images.unsplash.com/photo-1542272604-787c3835535d?w=500", "Roupas"),
        Product("Tênis", 250.00, "https://images.unsplash.com/photo-1542291026-7eec264c27ff?w=500", "Roupas"),
        
        // Livros
        Product("O Senhor dos Anéis", 89.90, "https://images.unsplash.com/photo-1621350233076-793ab993bc92?w=500", "Livros"),
        Product("1984", 35.00, "https://images.unsplash.com/photo-1543004271-47a881d09e1c?w=500", "Livros"),
        Product("Dom Casmurro", 25.00, "https://images.unsplash.com/photo-1512820790803-83ca734da794?w=500", "Livros")
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val rvProducts = findViewById<RecyclerView>(R.id.rvProducts)
        val bottomNavigation = findViewById<BottomNavigationView>(R.id.bottomNavigation)

        // Inicializa com Eletrônicos por padrão
        val initialProducts = allProducts.filter { it.category == "Eletrônicos" }
        adapter = ProductAdapter(initialProducts)
        rvProducts.layoutManager = LinearLayoutManager(this)
        rvProducts.adapter = adapter

        bottomNavigation.setOnItemSelectedListener { item ->
            val category = when (item.itemId) {
                R.id.nav_electronics -> "Eletrônicos"
                R.id.nav_clothing -> "Roupas"
                R.id.nav_books -> "Livros"
                else -> "Eletrônicos"
            }
            filterProducts(category)
            true
        }
    }

    private fun filterProducts(category: String) {
        val filteredList = allProducts.filter { it.category == category }
        adapter.updateProducts(filteredList)
    }
}