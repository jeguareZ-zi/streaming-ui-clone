package com.neonloop.yakmok.ui.home

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.neonloop.yakmok.databinding.ItemMedicineBinding

data class MedicationItem(
    val name: String,
    val time: String,
    val timeGroup: String,
    var isTaken: Boolean = false
)

class MedicationAdapter(
    private val items: MutableList<MedicationItem>
) : RecyclerView.Adapter<MedicationAdapter.MedicationViewHolder>() {

    inner class MedicationViewHolder(
        private val binding: ItemMedicineBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: MedicationItem) {

            binding.tvTimeGroup.text = item.timeGroup
            binding.tvMedicineName.text = item.name
            binding.tvMedicineTime.text = item.time

            binding.checkTaken.setOnCheckedChangeListener(null)

            binding.checkTaken.isChecked = item.isTaken

            binding.checkTaken.setOnCheckedChangeListener { _, isChecked ->
                item.isTaken = isChecked
            }
        }
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): MedicationViewHolder {

        val binding = ItemMedicineBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )

        return MedicationViewHolder(binding)
    }

    override fun onBindViewHolder(holder: MedicationViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size
}