package com.example.tarefasapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private val listaTarefas = mutableListOf<Tarefa>()
    private lateinit var adapter: TarefaAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etNome = findViewById<EditText>(R.id.etNome)
        val etDescricao = findViewById<EditText>(R.id.etDescricao)
        val btnAdicionar = findViewById<Button>(R.id.btnAdicionar)
        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)

        adapter = TarefaAdapter(listaTarefas)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        btnAdicionar.setOnClickListener {
            val nome = etNome.text.toString()
            val desc = etDescricao.text.toString()

            if (nome.isNotEmpty()) {
                listaTarefas.add(Tarefa(nome, desc, false))
                adapter.notifyItemInserted(listaTarefas.size - 1)
                etNome.text.clear()
                etDescricao.text.clear()
            }
        }
    }
}