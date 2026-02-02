package nz.ac.canterbury.seng303.groupf.utils

import android.annotation.SuppressLint
import android.app.PendingIntent
import android.util.Log
import com.google.android.gms.location.Geofence
import com.google.android.gms.location.GeofencingClient
import com.google.android.gms.location.GeofencingRequest
import nz.ac.canterbury.seng303.groupf.models.ChatLocation
/**creates geofencing**/
@SuppressLint("MissingPermission")
fun addGeofence(geofencingClient: GeofencingClient, geofencePendingIntent: PendingIntent) {
    val geofences = ChatLocation.getLocations().map { chat ->
        Geofence.Builder()
            .setRequestId(chat.chatRooms.first().roomName)
            .setCircularRegion(
                chat.location.lat,
                chat.location.lng,
                chat.radius.toFloat()
            )
            .setExpirationDuration(Geofence.NEVER_EXPIRE)
            .setTransitionTypes(
                Geofence.GEOFENCE_TRANSITION_ENTER or
                        Geofence.GEOFENCE_TRANSITION_EXIT
            )
            .build()
    }

    val geofencingRequest = GeofencingRequest.Builder()
        .setInitialTrigger(GeofencingRequest.INITIAL_TRIGGER_ENTER)
        .apply {
            geofences.forEach { addGeofence(it) }
        }
        .build()

    geofencingClient.addGeofences(geofencingRequest, geofencePendingIntent)
        .addOnSuccessListener {
            Log.d("GEOFENCE", "Geofences added successfully")
        }
        .addOnFailureListener {
                e ->
            Log.e("GEOFENCE", "Failed to add geofences", e)
        }
}


