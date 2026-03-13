#!/usr/bin/env kotlin

package com.example.greeting_app

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class GreetingActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_greeting)

        val greetingText = findViewById<TextView>(R.id.greetingText)

        val name = intent.getStringExtra("username")

        greetingText.text = "Hello, $name!"
    }
}