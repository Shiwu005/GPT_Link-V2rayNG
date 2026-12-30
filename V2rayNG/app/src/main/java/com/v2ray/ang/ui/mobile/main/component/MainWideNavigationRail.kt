package com.v2ray.ang.ui.mobile.main.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.v2ray.ang.R
import com.v2ray.ang.ui.mobile.compose.AppDivider

/**
 * Persistent navigation for wide layouts.
 *
 * The phone layout uses a modal drawer to keep the server list roomy. On a tablet or in landscape
 * there is enough horizontal space for a desktop-like rail, which keeps the most-used destinations
 * visible and removes an extra open/close step.
 */
@Composable
fun MainWideNavigationRail(
    onNavigate: (MainDestination) -> Unit,
    modifier: Modifier = Modifier,
) {
    NavigationRail(
        modifier = modifier,
        containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
        contentColor = MaterialTheme.colorScheme.onSurface,
    ) {
        Column(
            modifier = Modifier
                .fillMaxHeight()
                .verticalScroll(rememberScrollState())
                .padding(vertical = 8.dp),
        ) {
            Image(
                painter = painterResource(R.mipmap.ic_launcher_foreground),
                contentDescription = stringResource(R.string.app_name),
                modifier = Modifier
                    .size(40.dp)
                    .padding(4.dp),
            )
            Spacer(Modifier.height(8.dp))
            drawerItems.forEachIndexed { index, destination ->
                if (index == primaryDrawerItems.size) {
                    AppDivider(Modifier.padding(horizontal = 12.dp, vertical = 4.dp))
                }
                NavigationRailItem(
                    selected = false,
                    onClick = { onNavigate(destination) },
                    icon = {
                        Icon(
                            painter = painterResource(destination.iconRes),
                            contentDescription = stringResource(destination.labelRes),
                        )
                    },
                    label = { Text(stringResource(destination.labelRes)) },
                    alwaysShowLabel = true,
                )
            }
        }
    }
}
