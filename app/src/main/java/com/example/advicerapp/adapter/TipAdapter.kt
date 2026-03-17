package com.example.advicerapp.adapter

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.advicerapp.DetailActivity
import com.example.advicerapp.R
import com.example.advicerapp.model.Tip

class TipAdapter(private val tips: List<Tip>) :
    RecyclerView.Adapter<TipAdapter.TipViewHolder>() {

    class TipViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

        val dayText: TextView = itemView.findViewById(R.id.dayText)
        val titleText: TextView = itemView.findViewById(R.id.titleText)
        val descText: TextView = itemView.findViewById(R.id.descText)
        val image: ImageView = itemView.findViewById(R.id.tipImage)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TipViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_tip, parent, false)

        return TipViewHolder(view)
    }

    override fun onBindViewHolder(holder: TipViewHolder, position: Int) {

        val tip = tips[position]

        holder.dayText.text = holder.itemView.context.getString(R.string.day_label, tip.day)
        holder.titleText.setText(tip.titleResId)
        holder.descText.setText(tip.shortDescResId)
        holder.image.setImageResource(tip.imageResId)

        holder.itemView.setOnClickListener {

            val intent = Intent(holder.itemView.context, DetailActivity::class.java)

            intent.putExtra("title", tip.titleResId)
            intent.putExtra("text", tip.longDescResId)
            intent.putExtra("image", tip.imageResId)

            holder.itemView.context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int {
        return tips.size
    }
}
