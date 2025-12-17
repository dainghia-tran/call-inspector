package vn.dainghia.callinspector.data.repository

import io.ktor.client.call.body
import io.ktor.http.isSuccess
import vn.dainghia.callinspector.data.model.CallerInfoApiResponse
import vn.dainghia.callinspector.data.service.CallerInfoService
import vn.dainghia.callinspector.ui.model.CallerInfo
import javax.inject.Inject

class CallerInfoRepository @Inject constructor(private val service: CallerInfoService) {

    suspend fun searchCallerInfo(phoneNumber: String): Result<CallerInfo> {
        val response = service.searchCallerInfo(phoneNumber)
        if (response.status.isSuccess()) {
            val apiResponse: CallerInfoApiResponse = response.body()
            return Result.success(apiResponse.toCallerInfo())
        }
        return Result.failure(Exception(response.status.description))
    }

    private fun CallerInfoApiResponse.toCallerInfo(): CallerInfo = CallerInfo(
        name = data.label.extractValue(),
        phoneNumber = data.phone.extractValue(),
        provider = data.provider.extractValue()
    )

    /**
     * Extracts the value from a string formatted as "key: value".
     *
     * Because the data from API is in format "key: value", we need to extract the value part.
     */
    private fun String.extractValue(): String {
        return this.substringAfter(":", "").trim()
    }
}