package com.neonloop.yakmok.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.neonloop.yakmok.databinding.FragmentHomeBinding

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    private lateinit var medicationAdapter: MedicationAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val medicineList = mutableListOf(
            MedicationItem("비타민C", "아침 식후", "🌞 아침"),
            MedicationItem("NAC", "아침 식후", "🌞 아침"),
            MedicationItem("오메가3", "저녁 식후", "🌙 저녁"),
            MedicationItem("마그네슘", "자기 전", "😴 자기 전")
        )

        medicationAdapter = MedicationAdapter(medicineList)

        binding.recyclerViewMedicine.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = medicationAdapter
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}