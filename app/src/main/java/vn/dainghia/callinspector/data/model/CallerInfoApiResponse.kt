package vn.dainghia.callinspector.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CallerInfoApiResponse(
    @SerialName("data")
    val data: Data
) {
    @Serializable
    data class Data(
        @SerialName("info")
        val info: Info
    ) {
        @Serializable
        data class Info(
            @SerialName("category_id")
            val categoryId: String,
            @SerialName("label")
            val label: String,
            @SerialName("phone")
            val phone: String,
            @SerialName("provider")
            val provider: Provider,
            @SerialName("is_have")
            val isHave: Int,
            @SerialName("category_text")
            val categoryText: String? = null
        ) {
            @Serializable
            data class Provider(
                @SerialName("type")
                val type: String,
                @SerialName("name")
                val name: String
            )
        }
    }
}