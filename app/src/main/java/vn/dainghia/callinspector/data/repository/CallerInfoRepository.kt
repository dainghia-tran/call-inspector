package vn.dainghia.callinspector.data.repository

import io.ktor.client.call.body
import io.ktor.http.isSuccess
import vn.dainghia.callinspector.data.model.CallerInfoApiResponse
import vn.dainghia.callinspector.data.service.CallerInfoService
import vn.dainghia.callinspector.ui.model.CallerInfo
import javax.inject.Inject

class CallerInfoRepository @Inject constructor(
    private val service: CallerInfoService,
    private val appConfigRepository: AppConfigRepository
) {

    suspend fun searchCallerInfo(phoneNumber: String): Result<CallerInfo> {
        val response = service.searchCallerInfo(
            phoneNumber,
            appConfigRepository.getDeviceId(),
            appConfigRepository.getHash()
        )
        if (response.status.isSuccess()) {
            val apiResponse: CallerInfoApiResponse = response.body()
            return Result.success(apiResponse.toCallerInfo())
        }

        return Result.failure(Exception(response.status.description))
    }

    private fun CallerInfoApiResponse.toCallerInfo(): CallerInfo = CallerInfo(
        name = data.info.label,
        phoneNumber = data.info.phone,
        provider = data.info.provider.name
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