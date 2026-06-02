package com.example.ammarsiddhi.model

class UserModel (
      val id : String="",
      val fullName : String="",
      val email : String="",
      val phoneNumber : String="",
      val password : String="",
      val confirmPassword : String=""
){
    fun toMap():Map<String,Any>{
        return mapOf(
            "id" to id,
            "fullName" to fullName,
            "email" to email,
            "phoneNumber" to phoneNumber,
            "password" to password,
            "confirmPassword" to confirmPassword
        )
    }
}
