package nz.ac.canterbury.seng303.groupf.composables

import android.content.res.Configuration
import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.BasicAlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import nz.ac.canterbury.seng303.groupf.R
import nz.ac.canterbury.seng303.groupf.models.User
import nz.ac.canterbury.seng303.groupf.viewmodels.ColourSchemeViewModel
import nz.ac.canterbury.seng303.groupf.viewmodels.UserViewModel

/**settings screen layout, dropdown draw allows different lighting schemes for contrast and power savings**/
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    modifier: Modifier = Modifier,
    navController: NavController,
    colourScheme: String,
    colourSchemeViewModel: ColourSchemeViewModel,
    user: User,
    userViewModel: UserViewModel
) {

//  keeps track of if the "change username" dialog box is open
    var showDialog by remember { mutableStateOf(false) }
//  keeps track of if the "change colour scheme" dropdown is expanded or not
    var expanded by remember { mutableStateOf(false) }
//  tracks the user's username edits
    var newUsername by remember { mutableStateOf(user.username) }

    val context = LocalContext.current
    val configuration = LocalConfiguration.current
    val isPortrait = configuration.orientation == Configuration.ORIENTATION_PORTRAIT

    Column {
        //box for Settings title
        Box(
            modifier = modifier.padding(20.dp),
            contentAlignment = Alignment.TopStart
        ) {
            Text(
                text = stringResource(R.string.settings),
                style = MaterialTheme.typography.headlineLarge
            )
        }

        HorizontalDivider(thickness = 2.dp)

        //here's where all the settings options will go
        Column(
            modifier = if (isPortrait) Modifier.padding(top = 50.dp).fillMaxWidth()
            else Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            //button for changing username
            Button(
                onClick = { showDialog = true },
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier.width(300.dp).padding(bottom = 50.dp)
            ) {
                Text("Change Username", style = MaterialTheme.typography.bodyLarge)
            }

            //the button then opens a dialog box for the user to change their username
            if (showDialog) {
                BasicAlertDialog(
                    onDismissRequest = { showDialog = false; newUsername = user.username },
                    content = {
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                        ) {
                            Column(
                                modifier = Modifier.padding(20.dp)
                            ) {
                                OutlinedTextField(
                                    value = newUsername,
                                    onValueChange = { newUsername = it },
                                    label = { Text("Change Username") },
                                    singleLine = true,
                                    modifier = Modifier.padding(bottom = 20.dp)
                                )
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Button(
                                        colors = ButtonDefaults.buttonColors(
                                            MaterialTheme.colorScheme.background,
                                            MaterialTheme.colorScheme.primary
                                        ),
                                        onClick = {
                                            showDialog = false
                                            newUsername = user.username
                                        }
                                    ) { Text("Cancel") }
                                    Button(
                                        enabled = newUsername.isNotBlank() && newUsername != user.username,
                                        onClick = {
                                            userViewModel.updateUsername(newUsername)
                                            showDialog = false
                                            Toast.makeText(context, "Username changed to '$newUsername'", Toast.LENGTH_LONG).show()
                                        }
                                    ) { Text("Submit") }
                                }
                            }
                        }
                    }
                )
            }

//          dropdown for changing the colour scheme
            ExposedDropdownMenuBox(
                expanded = expanded,
                onExpandedChange = { expanded = !expanded },
            ) {
                TextField(
                    value = colourScheme,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text(stringResource(R.string.change_color_scheme)) },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                    modifier = Modifier.menuAnchor()
                )

                ExposedDropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false }
                ) {
                    DropdownMenuItem(
                        text = { Text(stringResource(R.string.light_mode)) },
                        onClick = {
                            colourSchemeViewModel.changeScheme("Light Mode")
                            expanded = false
                        }
                    )
                    DropdownMenuItem(
                        text = { Text(stringResource(R.string.dark_mode)) },
                        onClick = {
                            colourSchemeViewModel.changeScheme("Dark Mode")
                            expanded = false
                        }
                    )
                    DropdownMenuItem(
                        text = { Text(stringResource(R.string.high_contrast_light)) },
                        onClick = {
                            colourSchemeViewModel.changeScheme("High Contrast Light")
                            expanded = false
                        }
                    )
                    DropdownMenuItem(
                        text = { Text(stringResource(R.string.high_contrast_dark)) },
                        onClick = {
                            colourSchemeViewModel.changeScheme("High Contrast Dark")
                            expanded = false
                        }
                    )
                }
            }
        }
    }

}