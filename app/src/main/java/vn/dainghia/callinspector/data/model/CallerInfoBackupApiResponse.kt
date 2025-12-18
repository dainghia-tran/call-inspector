package vn.dainghia.callinspector.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CallerInfoBackupApiResponse(
    @SerialName("data")
    val data: Data
) {
    @Serializable
    data class Data(
        @SerialName("label")
        val label: String,
        @SerialName("phone")
        val phone: String,
        @SerialName("provider")
        val provider: String
    )
}
