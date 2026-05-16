package com.example.myapplication

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import kotlinx.android.synthetic.main.activity_show.*

class showActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_show)

        val name= arrayOf("الأسباط","حطة","الناظر","الجنائز","الحديد")
        val image= arrayOf(R.drawable.img,R.drawable.img_1,R.drawable.img_2,R.drawable.img_3,R.drawable.img_4)

        val location= arrayOf("يقع في السور الشمالي للمسجد الأقصى"," يقع في السور الشمالي للمسجد الأقصى."
            ,"يقع في السور الغربي للمسجد الأقصى، في الجزء الشمالي من هذا السور."," يقع في السور الشرقي للمسجد الأقصى."," يقع في السور الغربي للمسجد الأقصى.")

        val name3= arrayOf("مفتوح","مفتوح","مفتوح","مغلق","مفتوح")

        val info= arrayOf(" هو الباب الوحيد المفتوح في سور المسجد الشرقي والشمالي الذي يطل على ساحة مكشوفة واسعة (ساحة الغزالي)، ويقع بجواره مباشرة برج مئذنة الأسباط."
            ,"يقع في الحارة المعروفة باسمه (حارة باب حطة) داخل البلدة القديمة، وتحديداً بين مئذنة الأسباط وباب العتم (الملك فيصل)."
            ,"يُعرف أيضاً بباب المجلس لأنه يؤدي مباشرة إلى مقر المجلس الإسلامي الأعلى (دائرة الأوقاف حالياً)، وينتهي إليه طريق سوق علاء الدين البصيري."
            ,"يقع خلف المصلى المرواني تماماً، وهو مخفي خلف سور المسجد المشرف على مقبرة باب الرحمة الإسلامية التاريخية خارج أسوار البلدة القديمة."
            ," يقع تحديداً بين باب الناظر (شمالاً) وباب القتانين (جنوباً)، وينفذ إليه من طريق باب الحديد في الحي الإسلامي، وهو ممر مسقوف يضم المدارس التاريخية مثل المدرسة الأرغونية.")


        val my=CustomAdapter(this,name,name3,image)
        list.adapter=my

        list.setOnItemClickListener { adapterView, view, i, l ->
            val intent=Intent(this,detailActivity::class.java)
            intent.putExtra("name",name[i])
            intent.putExtra("location",location[i])
            intent.putExtra("info",info[i])
            intent.putExtra("hala",name3[i])
            intent.putExtra("image",image[i])
            startActivity(intent)
        }
    }
}