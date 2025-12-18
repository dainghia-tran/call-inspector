package vn.dainghia.callinspector.data.mapper

import vn.dainghia.callinspector.data.model.CallerInfoApiResponse
import vn.dainghia.callinspector.data.model.CallerInfoBackupApiResponse
import vn.dainghia.callinspector.ui.model.CallerInfo

fun CallerInfoApiResponse.toCallerInfo(): CallerInfo = CallerInfo(
    name = data.info.label,
    phoneNumber = data.info.phone,
    provider = data.info.provider.name,
    categoryText = data.info.categoryText,
    isSpam = when (data.info.categoryId.trim()) {
        "2" -> true
        else -> false
    }
)

fun CallerInfoBackupApiResponse.toCallerInfo(): CallerInfo = CallerInfo(
    name = data.label.extractValue(),
    phoneNumber = data.phone.extractValue(),
    provider = data.provider.extractValue()
)

/**
 * Extracts the value from a string formatted as "key: value".
 *
 * Because the data from API is in format "key: value", we need to extract the value part.
 */
private fun String.extractValue(): String = substringAfter(":", "").trim()