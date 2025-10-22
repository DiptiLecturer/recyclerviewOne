package org.freedu.basicrecyclerview

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import org.freedu.basicrecyclerview.databinding.ItemListBinding


class FlagAdapter(private val flagList: List<FlagModel>) :
    RecyclerView.Adapter<FlagAdapter.FlagViewHolder>() {


    inner class FlagViewHolder(val binding: ItemListBinding) : RecyclerView.ViewHolder(binding.root) {
    }
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FlagViewHolder {
        val binding = ItemListBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return FlagViewHolder(binding)
    }

    override fun onBindViewHolder(holder: FlagViewHolder, position: Int) {
        val flag =flagList[position]
       holder.binding.countryName.text = flag.name
       holder.binding.countrySubtitle.text = flag.subtitle
       holder.binding.cIV.setImageResource(flag.image)
    }

    override fun getItemCount(): Int {
        return flagList.size
    }


}