package com.nurseapp.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.nurseapp.R
import com.nurseapp.data.Nurse
import com.nurseapp.ui.viewmodel.NurseViewModel

@Composable
fun NurseListScreen(
    onBackClick: () -> Unit,
    nurseViewModel: NurseViewModel = viewModel()
) {
    var selectedName by remember { mutableStateOf("") }

    LaunchedEffect(Unit) {
        nurseViewModel.loadNurses()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(colorResource(R.color.app_background))
            .padding(24.dp)
    ) {
        Text(
            text = stringResource(R.string.lista_titulo),
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = colorResource(R.color.primary_dark)
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = if (selectedName.isEmpty()) {
                stringResource(R.string.lista_ninguno)
            } else {
                stringResource(R.string.lista_seleccionado, selectedName)
            },
            color = colorResource(R.color.text_secondary)
        )

        Spacer(modifier = Modifier.height(16.dp))

        when {
            nurseViewModel.isLoading -> {
                Box(
                    modifier = Modifier.weight(1f).fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }

            nurseViewModel.errorMessage != null -> {
                Text(
                    text = nurseViewModel.errorMessage!!,
                    color = colorResource(R.color.error)
                )
            }

            else -> {
                LazyColumn(modifier = Modifier.weight(1f)) {
                    items(nurseViewModel.nurses) { nurse ->
                        NurseRow(
                            nurse = nurse,
                            onClick = {
                                selectedName = "${nurse.name} ${nurse.surname}"
                            }
                        )
                    }
                }
            }
        }

        Button(
            onClick = onBackClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(stringResource(R.string.lista_volver))
        }
    }
}

@Composable
fun NurseRow(
    nurse: Nurse,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 10.dp)
            .background(
                colorResource(R.color.surface),
                RoundedCornerShape(12.dp)
            )
            .clickable { onClick() }
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = Icons.Default.Person,
            contentDescription = null,
            tint = colorResource(R.color.primary),
            modifier = Modifier.size(40.dp)
        )

        Spacer(modifier = Modifier.width(16.dp))

        Column {
            Text(
                text = "${nurse.name} ${nurse.surname}",
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold,
                color = colorResource(R.color.text_primary)
            )

            Text(
                text = nurse.email,
                color = colorResource(R.color.text_secondary)
            )
        }
    }
}