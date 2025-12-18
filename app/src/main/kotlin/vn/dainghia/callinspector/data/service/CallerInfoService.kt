package vn.dainghia.callinspector.data.service

import io.ktor.client.HttpClient
import io.ktor.client.request.forms.FormDataContent
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.client.statement.HttpResponse
import io.ktor.http.Parameters
import javax.inject.Inject

class CallerInfoService @Inject constructor(private val httpClient: HttpClient) {

    suspend fun searchCallerInfo(
        phoneNumber: String,
        deviceId: String,
        hash: String
    ): HttpResponse =
        httpClient.post("api/queryphone") {
            headers.apply {
                append("scdeviceid", deviceId)
                append("schash", hash)
            }
            setBody(
                FormDataContent(Parameters.build {
                    append("phone", phoneNumber)
                })
            )
        }

    suspend fun searchCallerInfoBackup(phoneNumber: String): HttpResponse =
        httpClient.get("apiopen/searchphone") {
            url {
                parameter("num", phoneNumber)
            }
        }
}