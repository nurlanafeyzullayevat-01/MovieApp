package com.example.movieapp.search

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.movieapp.databinding.ItemSearchBinding
import com.example.movieapp.model.Resultsrch


class SearchAdapter: RecyclerView.Adapter<SearchAdapter.SearchViewHolder>() {

    val searchList= arrayListOf<Resultsrch>()

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): SearchViewHolder {

        val view= ItemSearchBinding.inflate(LayoutInflater.from(parent.context),parent,false)
        return SearchViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: SearchViewHolder,
        position: Int
    ) {

        val item= searchList[position]
        holder.itemSearchBinding.movie= item
        holder.itemSearchBinding.executePendingBindings()

    }

    override fun getItemCount(): Int {
        return searchList.size
    }

    fun updateList(newList: List<Resultsrch>) {
        searchList.clear()
        searchList.addAll(newList)
        notifyDataSetChanged()
    }


    class SearchViewHolder(val itemSearchBinding: ItemSearchBinding):
            RecyclerView.ViewHolder(itemSearchBinding.root)

}