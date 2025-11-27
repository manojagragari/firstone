package com.example.firstone

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ca1 : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_ca1)
            var et1: EditText=findViewById(R.id.et1)
            var et2: EditText=findViewById(R.id.et2)
            var et3: EditText=findViewById(R.id.et3)
            var btn1: Button =findViewById(R.id.btn1)
            var tvr: TextView =findViewById(R.id.tvr)
        btn1.setOnClickListener {
            var a=et1.text.toString().trim()
            var b=et2.text.toString().trim()
            var c=et3.text.toString().trim()
            val d=a.toInt()+b.toInt()+c.toInt()
            val percentage=(d/300.0)*100
            val cgpa=percentage/10;
            tvr.text="calculated cgpa is: $cgpa"



        }
    }
}


