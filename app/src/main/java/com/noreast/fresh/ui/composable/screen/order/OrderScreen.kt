package com.noreast.fresh.ui.composable.screen.order

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.noreast.fresh.R
import com.noreast.fresh.data.entity.OrderEntity
import com.noreast.fresh.ui.composable.shared.XQLIContentWrapper
import com.noreast.fresh.ui.composable.shared.XQLIEmptyView
import com.noreast.fresh.ui.state.DataUiState
import com.noreast.fresh.ui.theme.XQLIAccent
import com.noreast.fresh.ui.theme.XQLIBackground
import com.noreast.fresh.ui.theme.XQLIBorder
import com.noreast.fresh.ui.theme.XQLIMuted
import com.noreast.fresh.ui.theme.XQLIPrimary
import com.noreast.fresh.ui.theme.XQLISurface
import com.noreast.fresh.ui.viewmodel.OrderViewModel
import org.koin.androidx.compose.koinViewModel
import java.time.format.DateTimeFormatter

@Composable
fun OrdersScreen(
    modifier: Modifier = Modifier,
    viewModel: OrderViewModel = koinViewModel(),
) {
    val ordersState by viewModel.ordersState.collectAsState()

    OrdersContent(
        ordersState = ordersState,
        modifier = modifier,
    )
}

@Composable
private fun OrdersContent(
    ordersState: DataUiState<List<OrderEntity>>,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier.fillMaxSize().background(XQLIBackground)) {

        XQLIContentWrapper(
            dataState = ordersState,
            modifier = Modifier.weight(1f),
            dataPopulated = {
                val data = (ordersState as DataUiState.Populated).data
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(data, key = { it.orderNumber }) { order ->
                        OrderCard(order = order)
                    }
                }
            },
            dataEmpty = {
                XQLIEmptyView(
                    primaryText = stringResource(R.string.orders_state_empty_primary_text),
                    modifier = Modifier.fillMaxSize(),
                )
            },
        )
    }
}

@Composable
private fun OrderCard(order: OrderEntity) {
    val dateFormatter = DateTimeFormatter.ofPattern("dd MMM yyyy, HH:mm")
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = XQLISurface),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = stringResource(R.string.order_number, order.orderNumber),
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = XQLIPrimary
                )
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = XQLIAccent.copy(alpha = 0.15f)
                ) {
                    Text(
                        text = "Confirmed",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = XQLIAccent,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = order.timestamp.format(dateFormatter),
                fontSize = 12.sp,
                color = XQLIMuted
            )

            Spacer(modifier = Modifier.height(10.dp))
            HorizontalDivider(color = XQLIBorder)
            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = stringResource(R.string.order_customer, order.customerFirstName, order.customerLastName),
                fontSize = 13.sp,
                color = XQLIPrimary
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = order.description, fontSize = 13.sp, color = XQLIMuted, lineHeight = 18.sp)

            Spacer(modifier = Modifier.height(10.dp))
            HorizontalDivider(color = XQLIBorder)
            Spacer(modifier = Modifier.height(10.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(text = "Collection within 24h", fontSize = 12.sp, color = XQLIMuted)
                Text(
                    text = "£%.2f".format(order.price),
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = XQLIAccent
                )
            }
        }
    }
}
