package com.example.gaitovdi_02_03

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController

class Main_screen : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.main_screen, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val item1 = view.findViewById<ConstraintLayout>(R.id.constraint1)
        val item2 = view.findViewById<ConstraintLayout>(R.id.constraint2)
        val item3 = view.findViewById<ConstraintLayout>(R.id.constraint3)
        val item4 = view.findViewById<ConstraintLayout>(R.id.constraint4)
        val item5 = view.findViewById<ConstraintLayout>(R.id.constraint5)

        fun onContactClicked(name: String, message: String, imageRes: Int) {
            val bundle = Bundle()
            bundle.putString("name", name)
            bundle.putString("message", message)
            bundle.putInt("image", imageRes)
            findNavController().navigate(R.id.action_form_to_list, bundle)
        }

        item1.setOnClickListener { onContactClicked("John Joshua", "Thanks for your service", R.drawable.first) }
        item2.setOnClickListener { onContactClicked("Chinonso James", "Alright, I will be waiting", R.drawable.five) }
        item3.setOnClickListener { onContactClicked("Raph Ron", "Thanks for your service", R.drawable.four) }
        item4.setOnClickListener { onContactClicked("Joy Ezekiel", "Thanks for your service", R.drawable.third) }
        item5.setOnClickListener { onContactClicked("Joy Ezekiel", "Thanks for your service", R.drawable.second) }

        view.findViewById<View>(R.id.appCompatButton2).setOnClickListener {
            findNavController().popBackStack()
        }
    }
}