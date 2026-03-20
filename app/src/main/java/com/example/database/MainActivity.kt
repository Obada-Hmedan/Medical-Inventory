package com.example.database

import android.content.Intent
import android.support.v7.app.AppCompatActivity
import android.os.Bundle
import kotlinx.android.synthetic.main.activity_main.*

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        buttonChooseActivity.setOnClickListener {
            val intent=Intent(this,ChooseActivity::class.java)
            startActivity(intent)
        }
        buttonadd.setOnClickListener {
            val intent=Intent(this,AddActivity::class.java)
            startActivity(intent)
        }
    }
}