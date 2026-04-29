package com.example.bustrackingapp.core.util

import com.example.bustrackingapp.R

object Constants {
    // Host address for backend. Choose depending on where you run the backend:
    // - Android emulator (default): use 10.0.2.2 to access host machine's localhost
    // - Genymotion emulator: use 10.0.3.2
    // - Physical device: use machine LAN IP (e.g., 192.168.x.x)
    private const val baseUrl = "http://10.0.2.2:3000"
//    const val baseUrl = "http://192.168.244.98:3000"   // example LAN IP
//    private const val baseUrl = "http://192.168.43.98:3000" // old
    const val apiBaseUrl = "$baseUrl/api/"
    const val socketBaseUrl = baseUrl

    const val userPrefs = "user_prefs"

    val busColor = mapOf<String, Int>(
        "red" to R.color.red,
        "green" to R.color.green,
        "blue" to R.color.blue,
        "orange" to R.color.orange,
        "other" to R.color.black
    )
    val busIcon = mapOf<String, Int>(
        "red" to R.drawable.bus_location_red,
        "green" to R.drawable.bus_location_green,
        "blue" to R.drawable.bus_location_blue,
        "orange" to R.drawable.bus_location_orange,
        "other" to R.drawable.locate_bus
    )

    val busStatus = mapOf<String, String>(
        "na" to "NA",
        "in_route" to "IN ROUTE",
        "delayed" to "DELAYED",
        "cancelled" to "CANCELLED",
        "break_down" to "BREAK DOWN",
    )

    object UserType{
        const val passenger = "passenger"
        const val driver = "driver"
    }

    val days = listOf("sunday", "monday", "tuesday", "wednesday", "thursday","friday","saturday")
}
//sealed class BusColorType(
//    val key : String,
//    val resColor : Int
//){
//    object Red : BusColorType(key = "red", resColor = R.color.red)
//    object Green : BusColorType(key = "green", resColor = R.color.green)
//    object Blue : BusColorType(key = "blue", resColor = R.color.blue)
//    object Orange : BusColorType(key = "orange", resColor = R.color.orange)
//}