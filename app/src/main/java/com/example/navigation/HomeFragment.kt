package com.example.navigation

import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.navigation.R

class HomeFragment : Fragment(R.layout.fragment_home) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val btnProfile = view.findViewById<Button>(R.id.btnProfile)

        btnProfile.setOnClickListener {
            val bundle = Bundle().apply {
                putString("username", "Shajidh")
            }

            // ✅ Navigate directly to ProfileFragment
            findNavController().navigate(R.id.profileFragment, bundle)
        }
    }
}
