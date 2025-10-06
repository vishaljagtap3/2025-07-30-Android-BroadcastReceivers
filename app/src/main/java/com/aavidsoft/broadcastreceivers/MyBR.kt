package com.aavidsoft.broadcastreceivers

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.util.Log
import android.widget.Toast

class MyBR : BroadcastReceiver() {

    override fun onReceive(context: Context?, intent: Intent?) {
        Log.e("tag", intent!!.action!!)
        Toast.makeText(context!!, intent!!.action, Toast.LENGTH_LONG).show()

        if(intent!!.action!! == Intent.ACTION_AIRPLANE_MODE_CHANGED) {
            if(intent!!.getBooleanExtra("state", false) == true) {
                Log.e("tag", "Airplane mode is: ON")
            }
            else {
                Log.e("tag", "Airplane mode is: OFF")
            }
        }

        if(intent!!.action!! == "in.bitcode.download.COMPLETE") {
            Log.e("tag", intent!!.getStringExtra("path")!!)
        }
    }

}