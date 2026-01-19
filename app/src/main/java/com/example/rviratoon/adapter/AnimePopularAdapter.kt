package com.example.rviratoon.adapter

import android.media.Image
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.rviratoon.R
import com.example.rviratoon.model.AnimeDetail
import com.bumptech.glide.Glide

class AnimePopularAdapter (private val animepopularList: List<AnimeDetail>): RecyclerView.Adapter<AnimePopularAdapter.ViewHolder>() {

    class ViewHolder(itemview: View): RecyclerView.ViewHolder(itemview){
        val title = itemview.findViewById<TextView>(R.id.tvTitle)
        val img = itemview.findViewById<ImageView>(R.id.imgImage)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.list_animepopular,parent,false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val anime = animepopularList[position]
        holder.title.text = anime.title

        Glide.with(holder.itemView.context)
            .load(anime.image)
            .into(holder.img)
    }

    override fun getItemCount(): Int {
        return animepopularList.size
    }

}