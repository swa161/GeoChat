package nz.ac.canterbury.seng303.groupf.composables

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import nz.ac.canterbury.seng303.groupf.R
import nz.ac.canterbury.seng303.groupf.models.Message

@Composable
fun MessageBubble(message: Message, isUser: Boolean) {
    /** text bubble for messages sent over chats **/
    Column(
        modifier = Modifier
            .padding(16.dp)
            .fillMaxWidth(),
        horizontalAlignment = if (isUser) Alignment.End else Alignment.Start

    ) {
    //  displays the message in a white bubble
        Box(
            modifier = Modifier
                .clip(RoundedCornerShape(10.dp))

                .background(MaterialTheme.colorScheme.primaryContainer)

                .width(300.dp)

        ) {
    //      displays the message content
            Text(
                text = message.content,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onPrimaryContainer,
                modifier = Modifier.padding(10.dp)
            )
        }
        Row(
            modifier = Modifier.padding(5.dp),
        ) {
//          displays the sender ID
           /* Text(
                text = stringResource(R.string.sender),
                style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.onBackground
            )

            */
            Text(
                //text = message.senderId.toString(),
                text = message.senderUsername,
                style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier
            )

//          displays the time the message was sent
            Text(
                text = "\t\t\t" + message.readableTime(),
                style = MaterialTheme.typography.bodyLarge.copy(fontStyle = FontStyle.Italic),
                modifier = Modifier
            )
        }
    }
}
