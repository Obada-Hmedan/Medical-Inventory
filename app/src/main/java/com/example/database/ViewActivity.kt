package com.example.database

import android.support.v7.app.AppCompatActivity
import android.os.Bundle
import kotlinx.android.synthetic.main.activity_search.*
import kotlinx.android.synthetic.main.activity_view.*

lateinit var data4:Database
class ViewActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_view)
        data4= Database(this)
        show()
    }
    fun show(){
        val db= data4.show()
        val adapter=CustomAdapter(this,db)
        gridview.adapter=adapter
    }
}