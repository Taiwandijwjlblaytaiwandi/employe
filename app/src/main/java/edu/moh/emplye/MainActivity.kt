package edu.moh.emplye

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import kotlinx.android.synthetic.main.activity_main.*

class MainActivity : AppCompatActivity() {
    lateinit var mydb: LibDatabase
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        //
        val p = P()
        mydb = LibDatabase(this)
        add.setOnClickListener {
            p.hours = hours.text.toString().toInt()
            p.name = name.text.toString()
            p.monthly = if(monthly.isEnabled) 1 else 0
            mydb.addEmployee(p)
            hours.text.clear()
            name.text.clear()
            monthly.resetPivot()
            Toast.makeText(this, "تم الاضافة بنجاح", Toast.LENGTH_LONG).show()
        }

        show.setOnClickListener {
            val intent = Intent(this, ListActivity::class.java)
            startActivity(intent)
        }
    }
}