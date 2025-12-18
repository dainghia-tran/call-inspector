package vn.dainghia.callinspector.data.repository

import com.google.firebase.Firebase
import com.google.firebase.remoteconfig.FirebaseRemoteConfig
import com.google.firebase.remoteconfig.remoteConfig
import vn.dainghia.callinspector.data.datastore.AppConfigDataStore
import javax.inject.Inject

class AppConfigRepository @Inject constructor(private val dataStore: AppConfigDataStore) {
    private val remoteConfig: FirebaseRemoteConfig = Firebase.remoteConfig

    suspend fun getShouldShowCallerInfoOverlay(): Boolean =
        dataStore.getShouldShowCallerInfoOverlay() ?: false

    suspend fun setShouldShowCallerInfoOverlay(shouldShow: Boolean): Unit =
        dataStore.setShouldShowCallerInfoOverlay(shouldShow)

    fun getDeviceId(): String = remoteConfig.getValue(KEY_DEVICE_ID).asString()

    fun getHash(): String = remoteConfig.getValue(KEY_HASH).asString()

    companion object {
        private const val KEY_DEVICE_ID = "device_id"
        private const val KEY_HASH = "hash"
    }
}