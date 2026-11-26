package com.example.gaitovdi_02_03

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController

class Rez_screen : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.rez_screen, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val name = requireArguments().getString("name")
        val message = requireArguments().getString("message")
        val imageResId = requireArguments().getInt("image", R.drawable.first)

        view.findViewById<ImageView>(R.id.image2).setImageResource(imageResId)
        view.findViewById<TextView>(R.id.naame).text = name
        view.findViewById<TextView>(R.id.text2).text = message

        view.findViewById<View>(R.id.appCompatButton2).setOnClickListener {
            findNavController().popBackStack()
        }
    }
}