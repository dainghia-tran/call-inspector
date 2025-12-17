package vn.dainghia.callinspector.data.service

import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import io.ktor.client.statement.HttpResponse
import javax.inject.Inject

class CallerInfoService @Inject constructor(private val httpClient: HttpClient) {

    suspend fun searchCallerInfo(phoneNumber: String): HttpResponse =
        httpClient.get("searchphone") {
            url {
                parameter("num", phoneNumber)
            }
        }
}