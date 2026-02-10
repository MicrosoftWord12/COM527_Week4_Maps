package com.microsoftword12.com527_week4_maps

import android.Manifest
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModel
import com.microsoftword12.com527_week4_maps.ui.base.DarkTheme
import com.microsoftword12.com527_week4_maps.device.LocationHandler
import com.microsoftword12.com527_week4_maps.device.PermissionHandler
import com.microsoftword12.com527_week4_maps.ui.views.GPSVM
import org.maplibre.android.geometry.LatLng
import org.maplibre.android.maps.Style

class MainActivity : ComponentActivity() {
    private lateinit var permissionHandler: PermissionHandler
    private lateinit var locationHandler: LocationHandler
    private val gpsViewModel: GPSVM by viewModels()
    val styleBuilder = Style.Builder().fromUri("https://tiles.openfreemap.org/styles/bright")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        locationHandler = LocationHandler(this, {
            val latLng = LatLng(it.latitude, it.longitude)

            gpsViewModel.latLng = latLng

            Log.d("GPS Model Lat Lng", gpsViewModel.latLng.toString())
        })
        permissionHandler = PermissionHandler(this, this)

        permissionHandler.permissionHandlerStartUp { results ->
            val allGrantedPermissions = results.values.all { it }
            if (allGrantedPermissions) {
                // Do Startup stuff here, haven't worked it out yet
                locationHandler.startGps()
            }
        }

        val perms = listOf<String>(
            Manifest.permission.ACCESS_COARSE_LOCATION,
            Manifest.permission.ACCESS_FINE_LOCATION,
        )

        permissionHandler.requestPermission(perms)

        val viewModels: Map<String, ViewModel> = mapOf(Pair<String, ViewModel>("GPS", gpsViewModel));

        enableEdgeToEdge()
        setContent {
            DarkTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    App(modifier = Modifier.padding(innerPadding), viewModels, styleBuilder)
                }
            }
        }
    }
}