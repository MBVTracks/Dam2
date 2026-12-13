package com.example.myapplication1miguelbarruz.data.remote.modelo

import com.example.myapplication1miguelbarruz.domain.model.Role
import com.google.gson.annotations.SerializedName

data class RoleDTO(
    @SerializedName("id")
    val id: Int,
    @SerializedName("name")
    val roleName: String
)
fun RoleDTO.toRole() : Role {
    return Role(
        id = this.id,
        name = this.roleName
    )
}