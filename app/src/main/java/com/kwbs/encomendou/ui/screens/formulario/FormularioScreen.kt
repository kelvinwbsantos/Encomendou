package com.kwbs.encomendou.ui.screens.formulario

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AttachMoney
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.Notes
import androidx.compose.material.icons.filled.Payments
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Save
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuAnchorType
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TimePicker
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.material3.rememberTimePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.kwbs.encomendou.data.model.StatusEncomenda
import com.kwbs.encomendou.ui.util.FormatUtils
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FormularioScreen(
    viewModel: FormularioViewModel,
    encomendaId: Long?,
    onNavegarVoltar: () -> Unit
) {
    val state by viewModel.uiState.collectAsState()

    LaunchedEffect(encomendaId) {
        if (encomendaId != null && encomendaId > 0) {
            viewModel.carregarEncomenda(encomendaId)
        }
    }

    LaunchedEffect(state.salvoComSucesso) {
        if (state.salvoComSucesso) {
            onNavegarVoltar()
        }
    }

    var mostrarDatePicker by remember { mutableStateOf(false) }
    var mostrarTimePicker by remember { mutableStateOf(false) }

    val tituloTela = if (encomendaId != null && encomendaId > 0) "Editar Encomenda" else "Nova Encomenda"

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(tituloTela, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onNavegarVoltar) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Voltar"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
    ) { innerPadding ->
        if (state.carregando) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Nome do Cliente
                OutlinedTextField(
                    value = state.nomeCliente,
                    onValueChange = viewModel::onNomeClienteChange,
                    label = { Text("Nome do Cliente *") },
                    leadingIcon = { Icon(Icons.Default.Person, contentDescription = null) },
                    isError = state.erroNomeCliente != null,
                    supportingText = state.erroNomeCliente?.let { { Text(it) } },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )

                // Telefone
                OutlinedTextField(
                    value = state.telefoneCliente,
                    onValueChange = viewModel::onTelefoneClienteChange,
                    label = { Text("Telefone / WhatsApp") },
                    leadingIcon = { Icon(Icons.Default.Phone, contentDescription = null) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )

                // Descrição dos Itens
                OutlinedTextField(
                    value = state.descricaoItens,
                    onValueChange = viewModel::onDescricaoItensChange,
                    label = { Text("Descrição dos Itens / Produtos *") },
                    leadingIcon = { Icon(Icons.Default.ShoppingBag, contentDescription = null) },
                    isError = state.erroDescricaoItens != null,
                    supportingText = state.erroDescricaoItens?.let { { Text(it) } },
                    modifier = Modifier.fillMaxWidth(),
                    minLines = 3,
                    maxLines = 5
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Valor Total
                    OutlinedTextField(
                        value = state.valorTotal,
                        onValueChange = viewModel::onValorTotalChange,
                        label = { Text("Valor Total (R$) *") },
                        leadingIcon = { Icon(Icons.Default.AttachMoney, contentDescription = null) },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                        isError = state.erroValorTotal != null,
                        supportingText = state.erroValorTotal?.let { { Text(it) } },
                        modifier = Modifier.weight(1f),
                        singleLine = true
                    )

                    // Valor Pago / Sinal
                    OutlinedTextField(
                        value = state.valorPago,
                        onValueChange = viewModel::onValorPagoChange,
                        label = { Text("Sinal / Valor Pago") },
                        leadingIcon = { Icon(Icons.Default.Payments, contentDescription = null) },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                        modifier = Modifier.weight(1f),
                        singleLine = true
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Data de Entrega
                    Box(modifier = Modifier.weight(1f)) {
                        OutlinedTextField(
                            value = FormatUtils.formatarData(state.dataEntregaEpochMillis),
                            onValueChange = {},
                            readOnly = true,
                            label = { Text("Data de Entrega") },
                            leadingIcon = { Icon(Icons.Default.CalendarToday, contentDescription = null) },
                            modifier = Modifier.fillMaxWidth()
                        )
                        Box(
                            modifier = Modifier
                                .matchParentSize()
                                .clickable { mostrarDatePicker = true }
                        )
                    }

                    // Hora de Entrega
                    Box(modifier = Modifier.weight(1f)) {
                        OutlinedTextField(
                            value = state.horaEntrega.ifBlank { "Sem hora" },
                            onValueChange = {},
                            readOnly = true,
                            label = { Text("Hora da Entrega") },
                            leadingIcon = { Icon(Icons.Default.Schedule, contentDescription = null) },
                            modifier = Modifier.fillMaxWidth()
                        )
                        Box(
                            modifier = Modifier
                                .matchParentSize()
                                .clickable { mostrarTimePicker = true }
                        )
                    }
                }

                // Dropdown Status Produção
                var statusExpanded by remember { mutableStateOf(false) }
                ExposedDropdownMenuBox(
                    expanded = statusExpanded,
                    onExpandedChange = { statusExpanded = !statusExpanded },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    OutlinedTextField(
                        value = state.statusEncomenda.rotulo,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Status da Encomenda") },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = statusExpanded) },
                        colors = ExposedDropdownMenuDefaults.outlinedTextFieldColors(),
                        modifier = Modifier
                            .fillMaxWidth()
                            .menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable)
                    )

                    ExposedDropdownMenu(
                        expanded = statusExpanded,
                        onDismissRequest = { statusExpanded = false }
                    ) {
                        StatusEncomenda.entries.forEach { status ->
                            DropdownMenuItem(
                                text = { Text(status.rotulo) },
                                onClick = {
                                    viewModel.onStatusEncomendaChange(status)
                                    statusExpanded = false
                                }
                            )
                        }
                    }
                }

                // Observações
                OutlinedTextField(
                    value = state.observacoes,
                    onValueChange = viewModel::onObservacoesChange,
                    label = { Text("Observações Adicionais") },
                    leadingIcon = { Icon(Icons.Default.Notes, contentDescription = null) },
                    modifier = Modifier.fillMaxWidth(),
                    minLines = 2,
                    maxLines = 4
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Botão Salvar
                Button(
                    onClick = viewModel::salvarEncomenda,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                ) {
                    Icon(Icons.Default.Save, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Salvar Encomenda", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
    }

    // Modal DatePicker
    if (mostrarDatePicker) {
        val datePickerState = rememberDatePickerState(
            initialSelectedDateMillis = state.dataEntregaEpochMillis
        )
        DatePickerDialog(
            onDismissRequest = { mostrarDatePicker = false },
            confirmButton = {
                TextButton(onClick = {
                    datePickerState.selectedDateMillis?.let { millis ->
                        viewModel.onDataEntregaChange(millis)
                    }
                    mostrarDatePicker = false
                }) {
                    Text("OK")
                }
            },
            dismissButton = {
                TextButton(onClick = { mostrarDatePicker = false }) {
                    Text("Cancelar")
                }
            }
        ) {
            DatePicker(state = datePickerState)
        }
    }

    // Modal TimePicker
    if (mostrarTimePicker) {
        val initialHour = state.horaEntrega.split(":").getOrNull(0)?.toIntOrNull() ?: 14
        val initialMinute = state.horaEntrega.split(":").getOrNull(1)?.toIntOrNull() ?: 0
        val timePickerState = rememberTimePickerState(
            initialHour = initialHour,
            initialMinute = initialMinute,
            is24Hour = true
        )

        androidx.compose.material3.AlertDialog(
            onDismissRequest = { mostrarTimePicker = false },
            confirmButton = {
                TextButton(onClick = {
                    val horaFormatada = String.format(Locale.getDefault(), "%02d:%02d", timePickerState.hour, timePickerState.minute)
                    viewModel.onHoraEntregaChange(horaFormatada)
                    mostrarTimePicker = false
                }) {
                    Text("OK")
                }
            },
            dismissButton = {
                TextButton(onClick = { mostrarTimePicker = false }) {
                    Text("Cancelar")
                }
            },
            text = {
                TimePicker(state = timePickerState)
            }
        )
    }
}
