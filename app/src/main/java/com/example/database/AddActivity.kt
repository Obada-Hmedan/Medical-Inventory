package com.example.database

import android.content.Intent
import android.support.v7.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import kotlinx.android.synthetic.main.activity_add.*
import kotlinx.android.synthetic.main.activity_main.*

lateinit var type:String
lateinit var data2:Database
class AddActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add)
        data2= Database(this)
        type=""
        buttonadditem.setOnClickListener {
            val name=editTextTextPersonName.text.toString()
            val quantity=editTextTextPersonName2.text.toString()
            val price=editTextTextPersonName3.text.toString()
            if (radioButtonliquid.isChecked==true){
                type="liquid"
            }else if (radioButtonneedle.isChecked==true){
                type="needle"
            }else if (radioButtonpills.isChecked==true){
                type="pills"
            }
            if (name=="" || quantity=="" || price==""){
                Toast.makeText(this,"تاكد من ادخل البيانات",Toast.LENGTH_SHORT).show()
            }else{
            data2.add(name,quantity.toInt(),price.toDouble(), type)
            }
            button.setOnClickListener {
                val intent=Intent(this,MainActivity::class.java)
                startActivity(intent)
            }
        }
    }
}