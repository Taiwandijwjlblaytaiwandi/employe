package edu.moh.emplye

import android.annotation.SuppressLint
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import kotlinx.android.synthetic.main.custom.view.*

class CustomAdapter(context: Context, private val dbString: ArrayList<P>) :
    ArrayAdapter<P>(context, R.layout.custom, dbString) {

    @SuppressLint("ViewHolder", "SetTextI18n")
    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val database = LibDatabase(context)
        val inflater = LayoutInflater.from(context).inflate(R.layout.custom, parent, false)

        inflater.cardView.textView1.text = "الايدي: " + dbString[position].id
        inflater.cardView.textView2.text = "اسم الموظف: " + dbString[position].name

        inflater.imageView.setOnClickListener {
            database.delete(P(null, dbString[position].name))
            dbString.removeAt(position) // بتمحي العنصر من ال listView
            notifyDataSetChanged()
        }

        return inflater
    }
}