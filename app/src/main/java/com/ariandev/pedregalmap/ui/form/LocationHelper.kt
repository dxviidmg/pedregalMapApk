package com.ariandev.pedregalmap.ui.form

import android.annotation.SuppressLint
import android.content.Context
import com.google.android.gms.location.LocationServices

@SuppressLint("MissingPermission")
fun getLastKnownLocation(
    context: Context,
    onResult: (lat: String, lon: String) -> Unit
) {
    val client = LocationServices.getFusedLocationProviderClient(context)
    client.lastLocation.addOnSuccessListener { location ->
        if (location != null) {
            onResult(
                location.latitude.toString(),
                location.longitude.toString()
            )
        }
    }
}