package nz.ac.canterbury.seng303.groupf.viewmodels

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import nz.ac.canterbury.seng303.groupf.models.User
import nz.ac.canterbury.seng303.groupf.models.User.Companion.makeUser
import nz.ac.canterbury.seng303.groupf.utils.userDataStore

class UserViewModel(application: Application) : AndroidViewModel(application) {
    private val store = application.applicationContext.userDataStore
    val user: StateFlow<User> = store.data
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = makeUser()
        )

    private fun update(block: (User) -> User) {
        viewModelScope.launch(Dispatchers.IO) {
            store.updateData(block)
        }
    }

    fun updateUsername(newUsername: String) = update {makeUser(newUsername)}
}