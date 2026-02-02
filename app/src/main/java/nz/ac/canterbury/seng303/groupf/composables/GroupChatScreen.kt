package nz.ac.canterbury.seng303.groupf.composables

import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.isImeVisible
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowCircleUp
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import nz.ac.canterbury.seng303.groupf.R
import nz.ac.canterbury.seng303.groupf.models.Message
import nz.ac.canterbury.seng303.groupf.models.User
import nz.ac.canterbury.seng303.groupf.viewmodels.ChatViewModel
import nz.ac.canterbury.seng303.groupf.viewmodels.ChatViewModelFactory
import nz.ac.canterbury.seng303.groupf.viewmodels.MessageViewModel
import nz.ac.canterbury.seng303.groupf.viewmodels.CreateMessageViewModel
import kotlin.random.Random

/**
 * A function to display the contents of a group chat page.
 * Eventually will list all messages from the past 24 hours and how many users are currently active,
 * and will allow users to send written messages or photos.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun GroupChatScreen(
    roomName: String,
    createMessageViewModel: CreateMessageViewModel = viewModel(),
    contentPadding: PaddingValues = PaddingValues(),
    user: User
)
{
    // creates a viewmodel instance tied to this room name
    val chatVM: ChatViewModel = viewModel(
        key = "room:$roomName",
        factory = ChatViewModelFactory(roomName)
    )
//  gets the list of messages from the firestore database
    val messages by chatVM.messages.collectAsStateWithLifecycle()
//  stores typed messages in the viewmodel
    val content = createMessageViewModel.content

    Column(modifier = Modifier.fillMaxSize()
        .padding(contentPadding) // draw UI above the bottombar

    ) {

//       displays the list of messages
//       fills all available vertical space
        MessageList(messages, modifier = Modifier.weight(1f)
            .fillMaxWidth())

//      detecting whether the keyboard is currently open
        val imeVisible = WindowInsets.isImeVisible
//      box for the "enter message" function
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .then(if(imeVisible) Modifier.imePadding() else Modifier.navigationBarsPadding())
                .padding(horizontal = 8.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                value = content,
                onValueChange = createMessageViewModel::updateContent,
                label = { Text(stringResource(R.string.enter_message)) },
                modifier = Modifier.weight(1f)
            )
            IconButton(modifier = Modifier.size(50.dp).padding(top = 5.dp), onClick = {
                if (content.isNotBlank()) {
                    chatVM.send(content, user.username)
                    createMessageViewModel.updateContent("")
                }
            }) {
                Icon(
                imageVector = Icons.Default.ArrowCircleUp,
                "Send message",
                modifier = Modifier.fillMaxSize(),
                tint = if (createMessageViewModel.content.isEmpty()) {
                    MaterialTheme.colorScheme.background
                } else {
                    MaterialTheme.colorScheme.primary
                })
            }
        }
    }

}