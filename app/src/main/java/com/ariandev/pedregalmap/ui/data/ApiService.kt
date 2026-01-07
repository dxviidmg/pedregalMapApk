package com.ariandev.pedregalmap.ui.data

import com.ariandev.pedregalmap.ui.form.IncidentRequest
import com.ariandev.pedregalmap.ui.form.IncidentResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface ApiService {

    @POST("api/incident/")
    suspend fun createIncident(
        @Body incident: IncidentRequest
    ): Response<IncidentResponse>

}