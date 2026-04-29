package com.example.bustrackingapp.feature_bus.presentation.all_buses

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.width
import androidx.compose.ui.Alignment
import androidx.compose.material3.Card
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.bustrackingapp.core.presentation.components.CustomLoadingIndicator
import com.example.bustrackingapp.core.presentation.components.RefreshContainer
import com.example.bustrackingapp.core.util.LoggerUtil
import com.example.bustrackingapp.feature_bus.domain.models.BusWithRoute
import com.example.bustrackingapp.feature_home.presentation.components.BusTile
import com.example.bustrackingapp.ui.theme.NavyBlue300
import com.example.bustrackingapp.ui.theme.Red400
import com.example.bustrackingapp.ui.theme.White
import com.google.accompanist.swiperefresh.SwipeRefresh
import com.google.accompanist.swiperefresh.rememberSwipeRefreshState


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AllBusesScreen(
    allBusesViewModel: AllBusesViewModel = hiltViewModel(),
    snackbarState : SnackbarHostState = remember { SnackbarHostState() },
    onBusClick : (String)->Unit
){
    val logger = LoggerUtil(c = "AllBusesScreen")
    LaunchedEffect(key1 = allBusesViewModel.uiState.error){
        if(allBusesViewModel.uiState.error!=null){
            snackbarState.showSnackbar(allBusesViewModel.uiState.error!!)
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("All Buses", style = MaterialTheme.typography.headlineSmall) }
            )
        },
        snackbarHost = {
            SnackbarHost(hostState = snackbarState){
                if(allBusesViewModel.uiState.error!=null){
                    Snackbar(snackbarData = it, containerColor = Red400, contentColor = White)
                }else{
                    Snackbar(snackbarData = it)
                }
            }
        }
    ) { paddingValues ->
        Box(modifier = Modifier.padding(paddingValues).fillMaxSize()){
            AllBusesList(
                buses = { allBusesViewModel.uiState.buses },
                isLoading = { allBusesViewModel.uiState.isLoading },
                isRefreshing = { allBusesViewModel.uiState.isRefreshing },
                onRefresh = allBusesViewModel::getAllBuses,
                onBusClick = onBusClick
            )
        }
    }

}

@Composable
private fun AllBusesList(
    buses : ()->List<BusWithRoute>,
    isLoading : ()->Boolean,
    isRefreshing : ()->Boolean,
    onRefresh : (isLoading : Boolean, isRefreshing : Boolean)->Unit,
    onBusClick : (String)->Unit
){
    if(isLoading()){
        return CustomLoadingIndicator()
    }

    if(buses().isEmpty()){
        return RefreshContainer(
            modifier = Modifier.fillMaxHeight(.8f),
            message = "No Buses Found!",
            onRefresh = { onRefresh(false, true) }
        )
    }

    SwipeRefresh(
        state = rememberSwipeRefreshState(isRefreshing = isRefreshing()),
        onRefresh = { onRefresh(false, true) }
    ){
        LazyColumn(
            content = {
                itemsIndexed(buses()){ index, item ->
                    if(index==0) Divider(color = NavyBlue300)

                    Card(modifier = Modifier
                        .fillMaxWidth()
                    ){
                        Row(modifier = Modifier.padding(8.dp), verticalAlignment = androidx.compose.ui.Alignment.CenterVertically){
                            BusTile(
                                routeNo = item.route.routeNo,
                                routeName = item.route.name,
                                vehNo = item.vehNo,
                                onClick = { onBusClick(item.vehNo) }
                            )

                            Spacer(modifier = Modifier.width(12.dp))

                            Column(modifier = Modifier.fillMaxWidth()){
                                Text(text = "Veh No: ${item.vehNo}", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                Text(text = "Route: ${item.route.routeNo} — ${item.route.name}", style = MaterialTheme.typography.bodyMedium, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                Text(text = "Status: ${item.status ?: "N/A"}", style = MaterialTheme.typography.bodySmall)
                            }
                        }
                    }

                    Divider(color = NavyBlue300)
                }
            },
            contentPadding = PaddingValues(8.dp)
        )
    }

}
