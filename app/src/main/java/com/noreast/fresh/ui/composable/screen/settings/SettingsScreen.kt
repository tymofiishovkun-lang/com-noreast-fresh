package com.noreast.fresh.ui.composable.screen.settings

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.noreast.fresh.R
import com.noreast.fresh.ui.theme.XQLIAccent
import com.noreast.fresh.ui.theme.XQLIBackground
import com.noreast.fresh.ui.theme.XQLIBorder
import com.noreast.fresh.ui.theme.XQLIMuted
import com.noreast.fresh.ui.theme.XQLIPrimary
import com.noreast.fresh.ui.theme.XQLISurface

@Composable
fun SettingsScreen(modifier: Modifier = Modifier) {
    val context = LocalContext.current

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(XQLIBackground)
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Text(text = "About", fontSize = 13.sp, fontWeight = FontWeight.SemiBold, color = XQLIMuted, modifier = Modifier.padding(bottom = 8.dp, start = 4.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = XQLISurface),
            elevation = CardDefaults.cardElevation(2.dp)
        ) {
            Column {
                SettingsRow(
                    icon = Icons.Default.Info,
                    label = stringResource(R.string.settings_screen_company_label),
                    value = stringResource(R.string.company_name)
                )
                HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp), color = XQLIBorder)
                SettingsRow(
                    icon = Icons.Default.Info,
                    label = stringResource(R.string.settings_screen_version_label),
                    value = stringResource(R.string.app_version)
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(text = "Support", fontSize = 13.sp, fontWeight = FontWeight.SemiBold, color = XQLIMuted, modifier = Modifier.padding(bottom = 8.dp, start = 4.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = XQLISurface),
            elevation = CardDefaults.cardElevation(2.dp)
        ) {
            val supportLink = stringResource(R.string.customer_support_link)
            SettingsRow(
                icon = Icons.Default.Phone,
                label = stringResource(R.string.settings_screen_customer_support_label),
                value = supportLink,
                isClickable = true,
                onClick = {
                    val intent = Intent(Intent.ACTION_VIEW, Uri.parse(supportLink))
                    context.startActivity(intent)
                }
            )
        }
    }
}

@Composable
private fun SettingsRow(
    icon: ImageVector,
    label: String,
    value: String,
    isClickable: Boolean = false,
    onClick: () -> Unit = {},
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .then(if (isClickable) Modifier.clickable(onClick = onClick) else Modifier)
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(imageVector = icon, contentDescription = null, tint = XQLIAccent, modifier = Modifier.size(20.dp))
        Column(modifier = Modifier.padding(start = 12.dp).weight(1f)) {
            Text(text = label, fontSize = 13.sp, color = XQLIMuted)
            Text(
                text = value,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                color = if (isClickable) XQLIAccent else XQLIPrimary
            )
        }
    }
}
