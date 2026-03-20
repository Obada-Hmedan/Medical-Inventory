package com.example.database

import android.app.Activity
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import kotlinx.android.synthetic.main.item.view.*
lateinit var data1:Database
class CustomAdapter(context: Context,private val objects: Array<DC>) :
    ArrayAdapter<DC>(context, R.layout.item, objects) {
    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        data1= Database(context)
        val l=LayoutInflater.from(context)
        val x=l.inflate(R.layout.item,parent,false)

        x.textViewcustom1.text=objects[position].name
        x.textViewcustom2.text=objects[position].quantity.toString()
        x.textViewcustom3.text=objects[position].price.toString()
        if (objects[position].type=="needle"){
            x.imageViewcustom.setImageResource(R.drawable.ic_baseline_edit_24)
        }else if (objects[position].type=="pills"){
            x.imageViewcustom.setImageResource(R.drawable.ic_baseline_cloud_circle_24)
        }else {
            x.imageViewcustom.setImageResource(R.drawable.ic_baseline_local_drink_24)
        }
        x.buttoncustom.setOnClickListener {
            data1.delete(objects[position].id)
            (context as Activity).recreate()
        }
        return x
    }
}