package com.example.myapplication

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import kotlinx.android.synthetic.main.activity_detail.*
import kotlinx.android.synthetic.main.activity_main.*

class detailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)
        var s=intent.extras
        val image= s?.get("image").toString().toInt()
        imageView.setImageResource(image)

        textView.text = intent.getStringExtra("name")
        imageView2.setImageResource(intent.getIntExtra("image", 0))
        textViewHalaValue.text = intent.getStringExtra("hala")
        textViewMawkeValue.text = intent.getStringExtra("location")
        textViewInfoValue.text = intent.getStringExtra("info")
    }
}