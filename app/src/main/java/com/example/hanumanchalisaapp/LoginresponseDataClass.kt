package com.example.hanumanchalisaapp

/**
 * Ye file aapke login data aur API response ke liye hai.
 * Aap isse Retrofit ke sath use kar sakte hain.
 */

// 1. Response Data Class (Server se jo data aayega)
data class responseDataClass(
    val status: String? = null,
    val message: String? = null,
    val user_id: String? = null,
    val data: UserDetails? = null
)

// 2. User Details (Response ke andar ka nested data)
data class UserDetails(
    val name: String? = null,
    val phone: String? = null
)

// 3. Request Data Class (Jo hum server ko bhejenge)
data class LoginRequest(
    val name: String,
    val phone: String,
    val action: String = "proceed"
)

// 4. Phone Login Data Class (Form ke liye)
data class PhoneLoginData(
    var name: String = "",
    var phone: String = "",
    var isValid: Boolean = false,
    var errorMessage: String = ""
) {
    // Validation function
    fun validate(): Boolean {
        errorMessage = when {
            name.trim().isEmpty() -> "Please enter your name"
            phone.trim().isEmpty() -> "Please enter your phone number"
            phone.length < 10 -> "Please enter a valid 10-digit phone number"
            !phone.matches(Regex("^[6-9]\\d{9}$")) -> "Please enter a valid Indian phone number"
            else -> ""
        }
        isValid = errorMessage.isEmpty()
        return isValid
    }

    // Convert to LoginRequest for API call
    fun toLoginRequest(): LoginRequest {
        return LoginRequest(
            name = name.trim(),
            phone = phone.trim(),
            action = "proceed"
        )
    }
}

// 5. Login State Class (UI state management ke liye)
data class LoginState(
    val isLoading: Boolean = false,
    val isSuccess: Boolean = false,
    val errorMessage: String? = null,
    val userData: UserDetails? = null
)

/* 
EXAMPLE JSON FORMAT:
{
  "status": "success",
  "message": "Welcome!",
  "user_id": "101",
  "data": {
    "name": "Dhruv",
    "phone": "9876543210"
  }
}
*/
