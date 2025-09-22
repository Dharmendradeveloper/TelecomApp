package com.telephony.telecomapp

import android.telecom.Call
import android.telecom.InCallService

class MyInCallService : InCallService() {
    override fun onCallAdded(call: Call) {
        super.onCallAdded(call)
        // Here you can show your custom UI or notify your app
    }

    override fun onCallRemoved(call: Call) {
        super.onCallRemoved(call)
    }
}
