package com.microsoftword12.com527_week4_maps

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModel
import com.microsoftword12.com527_week4_maps.ui.comp.StyledText
import com.microsoftword12.com527_week4_maps.ui.views.GPSVM
import org.maplibre.android.geometry.LatLng
import org.maplibre.android.maps.Style
import org.ramani.compose.CameraPosition
import org.ramani.compose.MapLibre

@Composable
fun App(modifier: Modifier, viewModels: Map<String, ViewModel>, styleBuilder: Style.Builder) {
    val gpsModel by remember { mutableStateOf(viewModels["GPS"] as GPSVM) }

    var lat by remember { mutableDoubleStateOf(0.0) }
    var long by remember { mutableDoubleStateOf(0.0) }

    gpsModel.latLngLiveData.observeForever {
        lat = it.latitude
        long = it.longitude
    }

    var latitudeLocation by remember { mutableStateOf("51.05")}
    var longitudeLocation by remember { mutableStateOf("-0.72")}

    var newCamPos by remember { mutableStateOf(CameraPosition(
        target = LatLng(latitudeLocation.toDoubleOrNull()!!, longitudeLocation.toDoubleOrNull()!!),
        zoom = 14.0
    )) }

    Column {
        Row {
            OutlinedTextField(latitudeLocation, onValueChange = {
                latitudeLocation = it
            }, modifier = modifier.weight(1.0f), label = {
                StyledText("Latitude", color = MaterialTheme.colorScheme.onPrimaryContainer)
            })

            OutlinedTextField(longitudeLocation, onValueChange = {
                longitudeLocation = it
            }, modifier = modifier.weight(1.0f), label = {
                StyledText("Longitude", color = MaterialTheme.colorScheme.onPrimaryContainer)
            })

            Button(onClick = {
                newCamPos = CameraPosition(
                    target = LatLng(latitudeLocation.toDoubleOrNull()!!, longitudeLocation.toDoubleOrNull()!!),
                    zoom = 14.0
                )

            }, modifier = modifier.weight(1.0f).align(alignment = Alignment.CenterVertically)) {
                StyledText("Find")
            }
        }

        MapLibre(modifier = Modifier.fillMaxSize(), styleBuilder = styleBuilder,
            cameraPosition = newCamPos
        )
    }
}