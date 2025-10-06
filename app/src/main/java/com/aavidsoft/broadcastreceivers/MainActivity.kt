package com.aavidsoft.broadcastreceivers

import android.annotation.SuppressLint
import android.content.Intent
import android.content.IntentFilter
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.aavidsoft.broadcastreceivers.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private val myBr = MyBR()

    private lateinit var binding : ActivityMainBinding
    private val stickyBR =  StickyBR()

    @SuppressLint("NewApi", "UnspecifiedRegisterReceiverFlag")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnRegister.setOnClickListener {
            val filter = IntentFilter()
            filter.addAction("in.bitcode.download.COMPLETE")
            filter.addAction(Intent.ACTION_BATTERY_LOW)
            filter.addAction(Intent.ACTION_AIRPLANE_MODE_CHANGED)
            filter.addAction(Intent.ACTION_DATE_CHANGED)
            registerReceiver(myBr, filter, RECEIVER_EXPORTED)
            filter.priority = 1000

            val filterNew = IntentFilter("in.bitcode.event.COMPLETE")
            registerReceiver(stickyBR, filterNew, RECEIVER_EXPORTED)
        }

        binding.btnUnRegister.setOnClickListener {
            unregisterReceiver(myBr)
            unregisterReceiver(stickyBR)
        }
    }
}