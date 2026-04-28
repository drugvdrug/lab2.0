package com.example.mylab

import android.graphics.Color
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment

class DetailFragment : Fragment() {

    private val TAG = "DetailFragment"

    companion object {
        private const val ARG_COLOR = "background_color"

        fun newInstance(color: Int): DetailFragment {
            val fragment = DetailFragment()
            val args = Bundle()
            args.putInt(ARG_COLOR, color)
            fragment.arguments = args
            return fragment
        }
    }

    private val backgroundColor: Int by lazy {
        arguments?.getInt(ARG_COLOR) ?: Color.GRAY
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        Log.d(TAG, "onCreateView() вызван")
        return inflater.inflate(R.layout.fragment_detail, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        Log.d(TAG, "onViewCreated() вызван")

        view.setRandomBackground()

        val textView = view.findViewById<TextView>(R.id.fragmentTextView)
        textView.text = "Цвет фона: ${backgroundColor.toString(16)}"
    }

    override fun onDestroyView() {
        super.onDestroyView()
        Log.d(TAG, "onDestroyView() вызван")

    }
}