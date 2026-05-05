package com.our.key.fragment

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.os.Looper
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.VideoView
import androidx.core.os.postDelayed
import com.our.key.Functions.loadFragment

import com.our.key.R
import com.our.key.auth.LoginActivity
import java.util.logging.Handler


class KeyboardFragment : Fragment() {


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        val view = inflater.inflate(R.layout.fragment_keyboard, container, false)
        val videoView = view.findViewById<VideoView>(R.id.videoView)
        val nextBtn = view.findViewById<Button>(R.id.button)

        nextBtn.setOnClickListener {
            startActivity(Intent(requireActivity(), LoginActivity::class.java))
            requireActivity().finish()
        }

        val uri = Uri.parse(
            "android.resource://${requireContext().packageName}/${R.raw.keyboard_animation}"
        )

        videoView.setVideoURI(uri)
        videoView.setOnPreparedListener { mp ->
            mp.isLooping = false
            mp.setVolume(0f, 0f)
            videoView.start()

            android.os.Handler(Looper.getMainLooper()).postDelayed({
                loadFragment(requireActivity(), SwitchFragment())
                videoView.pause()
                requireActivity().finish()// or stopPlayback()
                videoView.seekTo(0)        // rewind
            }, 3000) // 300 ms = 0.3 sec
        }

        return view
    }


}