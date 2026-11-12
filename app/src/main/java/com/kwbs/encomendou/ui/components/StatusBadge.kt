package com.kwbs.encomendou.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.kwbs.encomendou.data.model.StatusEncomenda
import com.kwbs.encomendou.data.model.StatusPagamento

@Composable
fun StatusEncomendaBadge(
    status: StatusEncomenda,
    modifier: Modifier = Modifier
) {
    val (backgroundColor, textColor) = when (status) {
        StatusEncomenda.PENDENTE -> Color(0xFFFFF3CD) to Color(0xFF856404)
        StatusEncomenda.EM_PRODUCAO -> Color(0xFFCCE5FF) to Color(0xFF004085)
        StatusEncomenda.PRONTA -> Color(0xFFD4EDDA) to Color(0xFF155724)
        StatusEncomenda.ENTREGUE -> Color(0xFFE2E3E5) to Color(0xFF383D41)
        StatusEncomenda.CANCELADA -> Color(0xFFF8D7DA) to Color(0xFF721C24)
    }

    Box(
        modifier = modifier
            .clip(RoundedCornerShape(8.dp))
            .background(backgroundColor)
            .padding(horizontal = 8.dp, vertical = 4.dp)
    ) {
        Text(
            text = status.rotulo,
            color = textColor,
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun StatusPagamentoBadge(
    status: StatusPagamento,
    modifier: Modifier = Modifier
) {
    val (backgroundColor, textColor) = when (status) {
        StatusPagamento.PENDENTE -> Color(0xFFF8D7DA) to Color(0xFF721C24)
        StatusPagamento.SINAL_PAGO -> Color(0xFFFFF3CD) to Color(0xFF856404)
        StatusPagamento.PAGO_TOTAL -> Color(0xFFD4EDDA) to Color(0xFF155724)
    }

    Box(
        modifier = modifier
            .clip(RoundedCornerShape(8.dp))
            .background(backgroundColor)
            .padding(horizontal = 8.dp, vertical = 4.dp)
    ) {
        Text(
            text = status.rotulo,
            color = textColor,
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold
        )
    }
}
