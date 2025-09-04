package com.example.movieapp.welcome

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.movieapp.databinding.ItemViewpagerBinding

class ViewPagerAdapter (private val items: List<String>): RecyclerView.Adapter<ViewPagerAdapter.ViewPagerViewHolder>() {



    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewPagerViewHolder {

        val view= ItemViewpagerBinding.inflate(LayoutInflater.from(parent.context),parent,false)
        return ViewPagerViewHolder(view)

    }

    override fun onBindViewHolder(
        holder: ViewPagerViewHolder,
        position: Int
    ) {

        holder.itemViewpagerBinding.textItem.text = items[position]

    }

    override fun getItemCount(): Int {
        return items.size
    }


    class ViewPagerViewHolder(val itemViewpagerBinding: ItemViewpagerBinding):
            RecyclerView.ViewHolder(itemViewpagerBinding.root)

}