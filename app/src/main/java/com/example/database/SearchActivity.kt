package com.example.database

import android.support.v7.app.AppCompatActivity
import android.os.Bundle
import kotlinx.android.synthetic.main.activity_search.*

lateinit var type2:String
lateinit var data3:Database
class SearchActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_search)
        type2=""
        data3=Database(this)

        buttonsearch.setOnClickListener {
            if (radioButtonliquid2.isChecked==true){
                type2="liquid"
            }else if (radioButtonneedle2.isChecked==true){
                type2="needle"
            }else if (radioButtonpills3.isChecked==true){
                type2="pills"
            }
            search()
        }
    }
    fun search(){
        val db= data3.search(type2)
        val adapter=CustomAdapter(this,db)
        listview.adapter=adapter
    }
}