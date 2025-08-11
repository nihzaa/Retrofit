package com.example.retrofit

import android.os.Bundle
import android.view.WindowInsetsAnimation
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.retrofit.adapter.UserAdapter
import com.example.retrofit.model.DataItem
import com.example.retrofit.model.ResponeUser
import com.example.retrofit.network.ApiConfig
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
/*
    * Nama     : Fiqri Sepdian Hermawan Putra
    * NIM      : 10122909
    * Kelas    : IF-13k
    * */

class MainActivity : AppCompatActivity() {

    private lateinit var adapter: UserAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)


        adapter = UserAdapter(mutableListOf())

        val recyclerView = findViewById<RecyclerView>(R.id.rv_users)
        recyclerView.setHasFixedSize(true)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        getUser()
    }

    private fun getUser(){
        val client = ApiConfig.getApiService().getListUsers("2")

        client.enqueue(object : Callback<ResponeUser> {
            override fun onResponse(call: Call<ResponeUser>, respone : Response<ResponeUser>){
                if(respone.isSuccessful){
                    val dataArray =respone.body()?.data as List<DataItem>
                    for (data in dataArray){
                        adapter.addUser(data)
                    }
                }
            }

            override fun onFailure(call: Call<ResponeUser>, t: Throwable) {
                Toast.makeText(this@MainActivity,t.message, Toast.LENGTH_SHORT).show()
                t.printStackTrace()
            }
        })
    }
}