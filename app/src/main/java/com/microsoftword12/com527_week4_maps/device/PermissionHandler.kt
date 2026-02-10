package com.microsoftword12.com527_week4_maps.device

import android.content.Context
import android.content.pm.PackageManager
import androidx.activity.result.ActivityResultCaller
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat

class PermissionHandler(val caller: ActivityResultCaller, val context: Context) {

    // This gets initialised in the #requestPermissionsOnStart method quite a clever thing really
    lateinit var launcher: ActivityResultLauncher<Array<String>>

    fun permissionHandlerStartUp(onResult: (granted: Map<String, Boolean>) -> Unit) {
        launcher = caller.registerForActivityResult(ActivityResultContracts.RequestMultiplePermissions()) { result ->
            onResult(result)
        }
    }

    // Android Docs
    // They are painful to read
    fun checkPermissionsGranted(permissions: List<String>): Boolean {
        for (perm in permissions) {
            if (ContextCompat.checkSelfPermission(context, perm) != PackageManager.PERMISSION_GRANTED) {
                return false
            }
        }
        return true
    }

    fun requestPermission(permissions: List<String>, onAlreadyGranted: () -> Unit = {}) {
        val missing = permissions.filter { perm ->
            ContextCompat.checkSelfPermission(context, perm) != PackageManager.PERMISSION_GRANTED
        }

        if (missing.isEmpty()) {
            onAlreadyGranted()
            return
        }

        launcher.launch(missing.toTypedArray())
    }
}
