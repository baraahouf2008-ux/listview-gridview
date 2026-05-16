package com.example.myapplication

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import kotlinx.android.synthetic.main.item.view.*

class CustomAdapter(context: Context, private val objects: Array<out String>,private val objects2: Array<out String>,private val images: Array<out Int>) :
    ArrayAdapter<String>(context, R.layout.item, objects) {


    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
    val l=LayoutInflater.from(context)
        val view=l.inflate(R.layout.item,parent,false)


        view.textView7.text=objects!![position]
        view.textView9.text=objects2!![position]
        view.imageView3.setImageResource(images!![position])

        return view
    }
}