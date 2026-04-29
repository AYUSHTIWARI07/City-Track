package com.example.bustrackingapp.feature_bus.presentation.all_buses

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.bustrackingapp.core.util.Resource
import com.example.bustrackingapp.feature_bus.domain.use_cases.GetAllBusesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import javax.inject.Inject


@HiltViewModel
class AllBusesViewModel @Inject constructor(
    private val getAllBusesUseCase: GetAllBusesUseCase
) : ViewModel(){

    var uiState by mutableStateOf(AllBusesUiState())
        private set

    init {
        getAllBuses(isLoading = true)
    }

    fun getAllBuses(isLoading : Boolean = false, isRefreshing : Boolean = false){
        if(uiState.isLoading || uiState.isRefreshing){
            return
        }

        getAllBusesUseCase().onEach { result ->
            uiState = when(result){
                is Resource.Success -> {
                    uiState.copy(buses = result.data?: emptyList(), isLoading = false, isRefreshing = false, error = null)
                }
                is Resource.Error -> {
                    uiState.copy(error = result.message, isLoading = false, isRefreshing = false)
                }
                is Resource.Loading -> {
                    uiState.copy(isLoading = isLoading, isRefreshing = isRefreshing, error = null)
                }
            }
        }.launchIn(viewModelScope)
    }

}
