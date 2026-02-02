package nz.ac.canterbury.seng303.groupf.models

import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import kotlinx.serialization.Serializable

@Serializable
data class User(
    val idString: String,
    val username: String
) {

    companion object {
        fun makeUser(username: String = "New user"): User {
            return User(Firebase.auth.currentUser?.uid ?: "", username)
        }
    }
}