package edu.moh.emplye

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import kotlinx.android.synthetic.main.activity_list.*

class ListActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_list)
        //
        val p = P()
        val mydb = LibDatabase(this)
        val d = mydb.databaseToString()
        listView.adapter = CustomAdapter(this, d)

        button.setOnClickListener {
            p.name = search.text.toString()
            val result = mydb.findEmplyee(p)
            listView.adapter = CustomAdapter(this, result)
        }
        
        listView.setOnItemClickListener { parent, view, position, id ->
            startActivity(Intent(this, UpdateActivity::class.java))
        }
    }
}