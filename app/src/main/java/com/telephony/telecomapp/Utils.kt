package com.telephony.telecomapp


import android.content.ComponentName
import android.content.Context
import android.telecom.PhoneAccount
import android.telecom.PhoneAccountHandle
import android.telecom.TelecomManager

fun registerPhoneAccount(context: Context) {
    val telecomManager = context.getSystemService(Context.TELECOM_SERVICE) as TelecomManager
    val componentName = ComponentName(context, MyConnectionService::class.java)
    val handle = PhoneAccountHandle(componentName, "MyAppAccount")

    val phoneAccount = PhoneAccount.builder(handle, "MyApp Calls")
        .setCapabilities(PhoneAccount.CAPABILITY_CALL_PROVIDER)
        .build()

    telecomManager.registerPhoneAccount(phoneAccount)
}
