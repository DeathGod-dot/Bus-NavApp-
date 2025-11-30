package com.example.busapp.tabs.model

data class Checkpoint(
    val stopId: String = "",
    val name: String = "",
    val latitude: Double = 0.0,
    val longitude: Double = 0.0,
    val sequence: Int = 0,
    val description: String = ""
) {
    /**
     * Validates that the checkpoint has valid coordinates
     */
    fun isValid(): Boolean {
        return latitude in -90.0..90.0 && 
               longitude in -180.0..180.0 &&
               name.isNotBlank()
    }
}
