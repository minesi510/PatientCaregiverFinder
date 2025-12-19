package com.example.caremate

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.fragment.app.Fragment

class OnboardingFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflates the reusable XML layout (fragment_onboarding.xml)
        return inflater.inflate(R.layout.fragment_onboarding, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // 1. Retrieve the content (title, description, image resource ID)
        // that was passed to the fragment from the adapter
        val title = arguments?.getString(ARG_TITLE)
        val description = arguments?.getString(ARG_DESCRIPTION)
        val imageRes = arguments?.getInt(ARG_IMAGE_RES) ?: 0

        // 2. Set the content onto the views loaded from the XML
        view.findViewById<TextView>(R.id.tvOnboardingTitle).text = title
        view.findViewById<TextView>(R.id.tvOnboardingDescription).text = description
        if (imageRes != 0) {
            view.findViewById<ImageView>(R.id.ivOnboardingImage).setImageResource(imageRes)
        }
    }

    companion object {
        private const val ARG_TITLE = "title"
        private const val ARG_DESCRIPTION = "description"
        private const val ARG_IMAGE_RES = "image_res"

        /**
         * Creates a new instance of the Fragment with content arguments.
         */
        fun newInstance(title: String, description: String, imageRes: Int): OnboardingFragment {
            val fragment = OnboardingFragment()
            fragment.arguments = Bundle().apply {
                putString(ARG_TITLE, title)
                putString(ARG_DESCRIPTION, description)
                putInt(ARG_IMAGE_RES, imageRes)
            }
            return fragment
        }
    }
}