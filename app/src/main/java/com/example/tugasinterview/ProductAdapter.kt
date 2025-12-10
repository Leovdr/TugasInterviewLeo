package com.example.tugasinterview

import android.view.LayoutInflater
import android.view.View
import android.view.View.OnClickListener
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

class ProductAdapter(
    private val items: List<Product>,
    private val onItemClick: (Product) -> Unit
) : RecyclerView.Adapter<ProductAdapter.ProductViewHolder>() {

    class ProductViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val cardView: CardView = itemView.findViewById(R.id.cardViewItem)
        val imgProduct: ImageView = itemView.findViewById(R.id.itemImg)
        val tvName: TextView = itemView.findViewById(R.id.itemName)
        val tvPrice: TextView = itemView.findViewById(R.id.itemPrice)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item, parent, false)   // nama file xml kamu
        return ProductViewHolder(view)
    }

    override fun getItemCount(): Int = items.size

    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        val item = items[position]
        holder.tvName.text = item.title
        holder.tvPrice.text = "$ ${item.price}"

        Glide.with(holder.itemView.context)
            .load(item.image)
            .fitCenter()
            .into(holder.imgProduct)

        holder.cardView.setOnClickListener {
            onItemClick(item)
        }
    }
}
