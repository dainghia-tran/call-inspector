package vn.dainghia.callinspector.ui.screen.home.search

import vn.dainghia.callinspector.ui.model.CallerInfo

sealed class SearchUiState {

    object Initial : SearchUiState()

    object Loading : SearchUiState()

    data class Error(val errorMessage: String) : SearchUiState()

    data class Success(val callerInfo: CallerInfo) : SearchUiState()
}