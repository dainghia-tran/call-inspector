package vn.dainghia.callinspector.ui.screen.home.settings

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import vn.dainghia.callinspector.data.repository.AppConfigRepository
import javax.inject.Inject

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val appConfigRepository: AppConfigRepository
) : ViewModel() {

    var shouldShowCallerInfoOverlay by mutableStateOf(false)
        private set

    init {
        viewModelScope.launch {
            shouldShowCallerInfoOverlay = appConfigRepository.getShouldShowCallerInfoOverlay()
        }
    }

    fun updateShouldShowCallerInfoOverlay(shouldShow: Boolean) {
        viewModelScope.launch {
            appConfigRepository.setShouldShowCallerInfoOverlay(shouldShow)
            shouldShowCallerInfoOverlay = shouldShow
        }
    }
}