package com.our.key.fragment

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.VideoView
import com.our.key.Functions.loadFragment
import com.our.key.MainActivity
import com.our.key.R
import com.our.key.auth.LoginActivity


class SwitchFragment : Fragment() {



    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        val view = inflater.inflate(R.layout.fragment_switch, container, false)


        val videoView = view.findViewById<VideoView>(R.id.videoView)
        val nextBtn = view.findViewById<Button>(R.id.button)

        nextBtn.setOnClickListener {
            startActivity(Intent(requireActivity(), LoginActivity::class.java))
            videoView.stopPlayback()
        }

        val uri = Uri.parse(
            "android.resource://${requireContext().packageName}/${R.raw.keyboard_switch}"
        )

        videoView.setVideoURI(uri)
        videoView.setOnPreparedListener {

            it.isLooping = false
            it.setVolume(0f, 0f)
            videoView.start()

        }
        videoView.setOnCompletionListener {
            loadFragment(requireActivity(), KeycapsFragment())
        }


        return view
    }


}