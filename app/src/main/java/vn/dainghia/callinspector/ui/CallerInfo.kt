package vn.dainghia.callinspector.ui

data class CallerInfo(
    val name: String,
    val phoneNumber: String,
    val provider: String,
    val isSpam: Boolean,
)
