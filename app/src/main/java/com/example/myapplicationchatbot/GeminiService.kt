package com.example.myapplicationchatbot.network

import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.Headers
import retrofit2.http.POST
import retrofit2.http.Url

data class Part(val text: String)
data class Content(val parts: List<Part>, val role: String = "user")
data class GeminiRequest(val contents: List<Content>)
data class GeminiResponse(val candidates: List<Candidate>)
data class Candidate(val content: Content)
