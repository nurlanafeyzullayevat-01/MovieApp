package com.example.movieapp.home

import android.view.LayoutInflater
import android.view.ViewGroup
import com.example.movieapp.databinding.ItemHomeBinding
import com.example.movieapp.model.Resulttop
import androidx.recyclerview.widget.RecyclerView

class HomeAdapter : RecyclerView.Adapter<HomeAdapter.HomeViewHolder>() {

    val homeList = arrayListOf<Resulttop>()


    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): HomeViewHolder {

        val view = ItemHomeBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return HomeViewHolder(view)

    }

    override fun onBindViewHolder(
        holder: HomeViewHolder,
        position: Int
    ) {

        val item = homeList[position]
        holder.itemHomeBinding.movie = item

    }

    override fun getItemCount(): Int {
        return homeList.size
    }

    fun updateList(newList: List<Resulttop>) {
        homeList.clear()
        homeList.addAll(newList)
        notifyDataSetChanged()
    }


    class HomeViewHolder(val itemHomeBinding: ItemHomeBinding) :
        RecyclerView.ViewHolder(itemHomeBinding.root)

}