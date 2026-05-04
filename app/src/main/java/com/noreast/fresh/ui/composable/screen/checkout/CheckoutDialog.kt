package com.noreast.fresh.ui.composable.screen.checkout

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.noreast.fresh.R
import com.noreast.fresh.data.entity.OrderEntity
import com.noreast.fresh.ui.theme.XQLIAccent
import com.noreast.fresh.ui.theme.XQLIMuted
import com.noreast.fresh.ui.theme.XQLIPrimary
import com.noreast.fresh.ui.theme.XQLISurface

@Composable
fun CheckoutDialog(
    order: OrderEntity,
    onConfirm: () -> Unit,
) {
    AlertDialog(
        onDismissRequest = onConfirm,
        containerColor = XQLISurface,
        icon = {
            Icon(
                imageVector = Icons.Default.CheckCircle,
                contentDescription = null,
                tint = XQLIAccent,
                modifier = Modifier.size(48.dp)
            )
        },
        title = {
            Text(
                text = stringResource(R.string.checkout_dialog_title),
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = XQLIPrimary,
                textAlign = TextAlign.Center
            )
        },
        text = {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = stringResource(R.string.checkout_dialog_order_number, order.orderNumber),
                    fontSize = 15.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = XQLIAccent,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = stringResource(R.string.checkout_dialog_processing_message),
                    fontSize = 14.sp,
                    color = XQLIMuted,
                    textAlign = TextAlign.Center,
                    lineHeight = 20.sp
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Total: £%.2f".format(order.price),
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = XQLIPrimary,
                    textAlign = TextAlign.Center
                )
            }
        },
        confirmButton = {
            Button(
                onClick = onConfirm,
                colors = ButtonDefaults.buttonColors(containerColor = XQLIAccent),
                modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp)
            ) {
                Text(text = "View My Orders", fontWeight = FontWeight.SemiBold)
            }
        }
    )
}
