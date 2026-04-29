package com.example.bustrackingapp.feature_bus.presentation.bus_details

import com.example.bustrackingapp.feature_bus.domain.models.BusWithRoute

data class BusDetailsUiState(
    val route : com.example.bustrackingapp.feature_bus_routes.domain.models.BusRouteWithStops?=null,
    val bus : BusWithRoute?=null,
    val isLoading : Boolean = false,
    val isRefreshing : Boolean = false,
    val error : String?=null
)