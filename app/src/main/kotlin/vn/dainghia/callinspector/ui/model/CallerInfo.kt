package vn.dainghia.callinspector.ui.model

data class CallerInfo(
    val name: String,
    val phoneNumber: String,
    val provider: String,
    val categoryText: String? = null,
    val isSpam: Boolean = false
)
