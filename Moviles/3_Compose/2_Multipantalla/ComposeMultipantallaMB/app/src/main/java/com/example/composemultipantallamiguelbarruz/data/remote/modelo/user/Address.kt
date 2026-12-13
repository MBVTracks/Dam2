package com.example.composemultipantallamiguelbarruz.data.remote.modelo.user

data class Address(
    val city: String,
    val geo: Geo,
    val street: String,
    val suite: String,
    val zipcode: String
)