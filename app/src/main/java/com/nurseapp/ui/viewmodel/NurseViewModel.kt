package com.nurseapp.ui.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nurseapp.data.ApiClient
import com.nurseapp.data.Nurse
import kotlinx.coroutines.launch

class NurseViewModel : ViewModel() {

    var nurses by mutableStateOf<List<Nurse>>(emptyList())
        private set

    var isLoading by mutableStateOf(false)
        private set

    var errorMessage by mutableStateOf<String?>(null)
        private set

    fun loadNurses() {
        viewModelScope.launch {
            isLoading = true
            errorMessage = null

            try {
                nurses = ApiClient.nurseApi.getNurses()
            } catch (e: Exception) {
                errorMessage = "No se pudo conectar con el servidor"
            } finally {
                isLoading = false
            }
        }
    }
}