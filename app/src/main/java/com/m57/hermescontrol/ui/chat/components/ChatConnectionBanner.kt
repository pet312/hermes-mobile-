package com.m57.hermescontrol.ui.chat.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.m57.hermescontrol.R
import com.m57.hermescontrol.data.ws.ConnectionStatus
import com.m57.hermescontrol.theme.LocalHermesStatusColors
import com.m57.hermescontrol.ui.common.ExpressiveCircularProgressIndicator as CircularProgressIndicator
import com.m57.hermescontrol.ui.common.ExpressiveTextButton as TextButton

/**
 * Top-anchored banner shown when the WebSocket connection is in a non-healthy
 * state (RECONNECTING / DISCONNECTED / NO_NETWORK / AUTH_EXPIRED).
 *
 * Extracted from the original ChatScreen.kt — see issue #621.
 */
@OptIn(ExperimentalLayoutApi::class, ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun ChatConnectionBanner(
    connectionStatus: ConnectionStatus,
    onReconnect: () -> Unit,
    onReloginClick: () -> Unit,
) {
    val isShown = connectionStatus != ConnectionStatus.CONNECTED
    val isConnecting =
        connectionStatus == ConnectionStatus.CONNECTING || connectionStatus == ConnectionStatus.RECONNECTING
    val statusColors = LocalHermesStatusColors.current
    val containerColor = if (isConnecting) statusColors.warningContainer else statusColors.errorContainer
    val foreground = if (isConnecting) statusColors.warning else statusColors.onErrorContainer
    val motion = MaterialTheme.motionScheme
    AnimatedVisibility(
        visible = isShown,
        enter =
            expandVertically(animationSpec = motion.fastSpatialSpec()) +
                fadeIn(animationSpec = motion.fastEffectsSpec()),
        exit =
            shrinkVertically(animationSpec = motion.fastSpatialSpec()) +
                fadeOut(animationSpec = motion.fastEffectsSpec()),
    ) {
        Surface(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 4.dp),
            shape = MaterialTheme.shapes.large,
            color = containerColor,
            contentColor = foreground,
        ) {
            Column(modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    if (isConnecting) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(20.dp),
                            strokeWidth = 2.dp,
                            color = foreground,
                        )
                    } else {
                        Icon(
                            imageVector = Icons.Filled.Warning,
                            contentDescription = null,
                            modifier = Modifier.size(20.dp),
                        )
                    }
                    Text(
                        modifier = Modifier.weight(1f),
                        text =
                            when (connectionStatus) {
                                ConnectionStatus.CONNECTING -> stringResource(R.string.chat_status_connecting)
                                ConnectionStatus.RECONNECTING -> stringResource(R.string.chat_status_reconnecting)
                                ConnectionStatus.DISCONNECTED -> stringResource(R.string.chat_status_disconnected)
                                ConnectionStatus.NO_NETWORK -> stringResource(R.string.chat_status_no_network)
                                ConnectionStatus.AUTH_EXPIRED -> stringResource(R.string.chat_status_auth_expired)
                                ConnectionStatus.CONNECTED -> stringResource(R.string.nav_drawer_connected)
                            },
                        style = MaterialTheme.typography.bodyMedium,
                    )
                }
                if (!isConnecting && isShown) {
                    Spacer(modifier = Modifier.size(4.dp))
                    FlowRow(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.End,
                    ) {
                        if (
                            connectionStatus == ConnectionStatus.DISCONNECTED ||
                            connectionStatus == ConnectionStatus.AUTH_EXPIRED
                        ) {
                            TextButton(
                                onClick = onReloginClick,
                                colors = ButtonDefaults.textButtonColors(contentColor = foreground),
                            ) {
                                Text(stringResource(R.string.chat_action_relogin))
                            }
                        }
                        if (
                            connectionStatus == ConnectionStatus.DISCONNECTED ||
                            connectionStatus == ConnectionStatus.NO_NETWORK
                        ) {
                            TextButton(
                                onClick = onReconnect,
                                colors = ButtonDefaults.textButtonColors(contentColor = foreground),
                            ) {
                                Text(stringResource(R.string.chat_action_reconnect))
                            }
                        }
                    }
                }
            }
        }
    }
}
