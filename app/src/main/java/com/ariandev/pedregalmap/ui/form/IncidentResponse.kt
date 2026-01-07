package com.ariandev.pedregalmap.ui.form

data class IncidentResponse(
    val id: Int,
    val category: String,
    val severity: String,
    val status: String,
    val title: String,
    val description: String,
    val created_at: String,
    val updated_at: String,
    val latitude: String,
    val longitude: String
)