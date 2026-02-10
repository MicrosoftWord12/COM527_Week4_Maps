package com.microsoftword12.com527_week4_maps.ui.views

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import org.maplibre.android.geometry.LatLng

class GPSVM: ViewModel() {
    var latLng = LatLng(0.0, 0.0)
        set(value) {
            field = value
            latLngLiveData.value = value
        }

    var latLngLiveData = MutableLiveData<LatLng>(latLng)
}