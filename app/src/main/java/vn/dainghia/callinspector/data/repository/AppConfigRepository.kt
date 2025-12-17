package vn.dainghia.callinspector.data.repository

import vn.dainghia.callinspector.data.datastore.AppConfigDataStore
import javax.inject.Inject

class AppConfigRepository @Inject constructor(private val dataStore: AppConfigDataStore) {

    suspend fun getShouldShowCallerInfoOverlay(): Boolean =
        dataStore.getShouldShowCallerInfoOverlay() ?: false

    suspend fun setShouldShowCallerInfoOverlay(shouldShow: Boolean): Unit =
        dataStore.setShouldShowCallerInfoOverlay(shouldShow)
}