package com.example.bustrackingapp.feature_bus.presentation.all_buses

import com.example.bustrackingapp.feature_bus.domain.models.BusWithRoute

data class AllBusesUiState(
    val buses : List<BusWithRoute> = emptyList(),
    val isLoading : Boolean = false,
    val isRefreshing : Boolean = false,
    val error : String? = null
)
