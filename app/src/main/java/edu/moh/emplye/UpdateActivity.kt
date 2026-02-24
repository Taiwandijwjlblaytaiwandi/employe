package edu.moh.emplye

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle

class UpdateActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_update)
        //
        textView3.text = "عدد الساعات: " + dbString[position].hours
        textView4.text = "الراتب: " + dbString[position].monthly
    }
}