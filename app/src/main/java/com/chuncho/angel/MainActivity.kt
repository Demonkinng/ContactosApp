package com.chuncho.angel

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.DividerItemDecoration
import androidx.recyclerview.widget.LinearLayoutManager
import com.android.volley.Request
import com.android.volley.toolbox.JsonArrayRequest
import com.android.volley.toolbox.Volley
import com.chuncho.angel.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setOnClickListeners()
        binding.recyclerviewContacts.addItemDecoration(
            DividerItemDecoration(
                binding.recyclerviewContacts.getContext(),
                DividerItemDecoration.VERTICAL
            )
        )
        binding.recyclerviewContacts.layoutManager = LinearLayoutManager(this)
        binding.recyclerviewContacts.setHasFixedSize(true)
    }

    private fun setOnClickListeners() {
        binding.buttonQuery.setOnClickListener {
            var requestQueue = Volley.newRequestQueue(this)
            val url = "https://jsonplaceholder.typicode.com/users"

            var contacts = arrayListOf<Contact>()
            val jsonObjectRequest = JsonArrayRequest(
                Request.Method.GET, url, null,
                { response ->
                    contacts.add(
                        Contact(
                            0,
                            "Angel Chuncho",
                            "0999999999",
                            "angel.chuncho@hotmail.com"
                        )
                    )
                    for (i in 0 until response.length()) {
                        val user = response.getJSONObject(i)
                        val userId = user.getString("id").toInt()
                        val name = user.getString("name")
                        //val username = user.getString("username")
                        val emailAddress = user.getString("email")
                        //val address = c.getJSONObject("address")
                        val phone = user.getString("phone")
                        contacts.add(
                            Contact(userId, name, phone, emailAddress)
                        )
                    }
                    binding.recyclerviewContacts.adapter = ContactAdapter(contacts)
                },
                { error ->
                    Log.e(
                        "Volley",
                        "Error: ${error.message}"
                    )
                    Toast.makeText(this, "Error reading WS: ${error.message}", Toast.LENGTH_SHORT)
                        .show()
                })
            requestQueue.add(jsonObjectRequest)
        }
        binding.buttonSave.setOnClickListener { }
    }
}