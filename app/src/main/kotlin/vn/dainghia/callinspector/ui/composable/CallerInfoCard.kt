package vn.dainghia.callinspector.ui.composable

import android.content.res.Configuration.UI_MODE_NIGHT_NO
import android.content.res.Configuration.UI_MODE_NIGHT_YES
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import vn.dainghia.callinspector.R
import vn.dainghia.callinspector.ui.model.CallerInfo
import vn.dainghia.callinspector.ui.theme.CallInspectorTheme

@Composable
fun CallerInfoCard(
    callerInfo: CallerInfo,
    modifier: Modifier = Modifier,
    onCloseClick: (() -> Unit)? = null,
    onDrag: (Offset) -> Unit = {}
) {
    Box(
        modifier = modifier
            .pointerInput(Unit) {
                detectDragGestures { change, dragAmount ->
                    change.consume()
                    onDrag(dragAmount)
                }
            }
            .fillMaxWidth()
            .background(
                MaterialTheme.colorScheme.primary,
                shape = RoundedCornerShape(size = 24.dp)
            )
            .padding(16.dp),
    ) {
        Column {
            Row(verticalAlignment = Alignment.CenterVertically) {
                CircleName(name = callerInfo.name)
                Column(
                    modifier = Modifier
                        .padding(start = 8.dp)
                        .weight(1f)
                ) {
                    val displayName = callerInfo.name.ifBlank {
                        stringResource(R.string.unknown)
                    }
                    Text(
                        displayName,
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onPrimary
                    )
                    if (callerInfo.categoryText?.isNotBlank() == true) {
                        Text(
                            callerInfo.categoryText,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onPrimary
                        )
                    }
                }
                if (callerInfo.isSpam) {
                    SpamWarning()
                }
                if (onCloseClick != null) {
                    CloseButton(onCloseClick)
                }
            }
            HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
            PhoneInformation(
                callerInfo.phoneNumber,
                callerInfo.provider,
                modifier = Modifier.padding(top = 8.dp)
            )
        }
    }
}

@Composable
private fun SpamWarning(modifier: Modifier = Modifier) {
    Row(
        modifier = modifier
            .background(
                MaterialTheme.colorScheme.error,
                shape = RoundedCornerShape(size = 12.dp)
            )
            .padding(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            Icons.Default.Warning,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onError
        )
        Text(
            stringResource(R.string.spam),
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onError
        )
    }
}

@Composable
private fun CloseButton(onCloseClick: () -> Unit, modifier: Modifier = Modifier) {
    Icon(
        imageVector = Icons.Default.Close,
        contentDescription = null,
        tint = MaterialTheme.colorScheme.onPrimaryContainer,
        modifier = modifier
            .padding(start = 8.dp)
            .background(
                MaterialTheme.colorScheme.primaryContainer,
                shape = RoundedCornerShape(size = 16.dp)
            )
            .padding(4.dp)
            .clickable { onCloseClick() }
    )
}

@Composable
private fun CircleName(name: String, modifier: Modifier = Modifier) {
    val trimmedName = name.trim()
    val lastNameFirstChar = if (trimmedName.isEmpty()) {
        ""
    } else {
        val index = trimmedName.lastIndexOf(" ")
        if (index != -1 && index + 1 < trimmedName.length) {
            trimmedName[index + 1].uppercaseChar().toString()
        } else {
            trimmedName.first().uppercaseChar().toString()
        }
    }
    Box(
        modifier = modifier
            .size(50.dp)
            .background(
                MaterialTheme.colorScheme.surface,
                shape = RoundedCornerShape(size = 25.dp)
            ),
        contentAlignment = Alignment.Center
    ) {
        Text(
            lastNameFirstChar,
            fontSize = 21.sp,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}

@Composable
private fun PhoneInformation(phoneNumber: String, provider: String, modifier: Modifier = Modifier) {
    Text(
        stringResource(R.string.phone),
        modifier = modifier,
        style = MaterialTheme.typography.titleMedium,
        color = MaterialTheme.colorScheme.onSecondary
    )
    Text(
        text = "$phoneNumber (${provider})",
        style = MaterialTheme.typography.bodyMedium,
        modifier = Modifier.padding(top = 4.dp),
        color = MaterialTheme.colorScheme.primaryContainer
    )
}

@Preview(uiMode = UI_MODE_NIGHT_NO)
@Preview(uiMode = UI_MODE_NIGHT_YES)
@Composable
private fun CallerInfoCardPreview() {
    val callerInfo = CallerInfo(
        name = "John Doe",
        phoneNumber = "+1 234 567 890",
        provider = "Verizon",
        categoryText = "Telemarketer",
        isSpam = true
    )

    CallInspectorTheme {
        CallerInfoCard(callerInfo, onCloseClick = {})
    }
}