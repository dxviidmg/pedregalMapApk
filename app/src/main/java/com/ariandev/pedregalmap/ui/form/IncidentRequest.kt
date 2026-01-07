package com.ariandev.pedregalmap.ui.form

data class IncidentRequest(
    val category: String,
    val severity: String,
    val status: String,
    val title: String,
    val description: String,
    val latitude: String,
    val longitude: String
)