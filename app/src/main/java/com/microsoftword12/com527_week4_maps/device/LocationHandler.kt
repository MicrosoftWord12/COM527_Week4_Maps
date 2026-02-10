package com.microsoftword12.com527_week4_maps.device

import android.annotation.SuppressLint
import android.content.Context
import android.content.Context.LOCATION_SERVICE
import android.location.Location
import android.location.LocationListener
import android.location.LocationManager
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf

class LocationHandler(val context: Context,  val moveUp: (Location) -> Unit): LocationListener{

    private var location: MutableState<Location?> = mutableStateOf(null)

    @SuppressLint("MissingPermission")
    fun startGps() {
        val mgr = context.getSystemService(LOCATION_SERVICE) as LocationManager
        mgr.requestLocationUpdates(LocationManager.GPS_PROVIDER, 500, 0f, this)
    }

    override fun onLocationChanged(location: Location) {
        if (this.location.value != location) {
            this.location = mutableStateOf(location)
//            Log.d("OnLocationChanged", "${location.latitude}, ${location.longitude}")
//            Log.d("OnLocationChangedSaved", this.location.value.toString())
//            Log.d("OnLocationChanged", location.toString())
            moveUp(location)
        }
    }
}