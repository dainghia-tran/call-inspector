package vn.dainghia.callinspector.data.repository

import io.ktor.client.call.body
import io.ktor.http.isSuccess
import vn.dainghia.callinspector.data.mapper.toCallerInfo
import vn.dainghia.callinspector.data.model.CallerInfoApiResponse
import vn.dainghia.callinspector.data.model.CallerInfoBackupApiResponse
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
        // Fallback to backup API if the primary API fails
        val backupResponse = service.searchCallerInfoBackup(phoneNumber)
        if (backupResponse.status.isSuccess()) {
            val backupApiResponse: CallerInfoBackupApiResponse = backupResponse.body()
            return Result.success(backupApiResponse.toCallerInfo())
        }
        return Result.failure(Exception(response.status.description))
    }
}