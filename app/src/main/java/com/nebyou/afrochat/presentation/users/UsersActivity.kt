package com.nebyou.afrochat.presentation.users

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.nebyou.afrochat.domain.models.User
import com.nebyou.afrochat.presentation.chat.ChatActivity
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class UsersActivity : ComponentActivity() {

    private val viewModel: UsersViewModel by viewModels()

    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Scaffold(
                    topBar = {
                        TopAppBar(
                            title = { Text("AfroChat Contacts") }
                        )
                    }
                ) { innerPadding ->
                    UsersList(
                        modifier = Modifier.padding(innerPadding),
                        users = listOf(
                            User("alice", "Alice Wonder", null, 0L, true),
                            User("bob", "Bob Smith", null, 0L, false)
                        ),
                        onUserClick = { user ->
                            val intent = Intent(this@UsersActivity, ChatActivity::class.java).apply {
                                putExtra("CHAT_ID", "alice_bob") // Sample composite
                                putExtra("RECEIVER_ID", user.username)
                                putExtra("RECEIVER_NAME", user.displayName)
                            }
                            startActivity(intent)
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun UsersList(
    modifier: Modifier = Modifier,
    users: List<User>,
    onUserClick: (User) -> Unit
) {
    LazyColumn(modifier = modifier.fillMaxSize()) {
        items(users) { user ->
            UserAdapterItem(user, onClick = { onUserClick(user) })
        }
    }
}

@Composable
fun UserAdapterItem(user: User, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = Icons.Default.Person,
            contentDescription = "Profile",
            modifier = Modifier.size(48.dp)
        )
        Spacer(modifier = Modifier.width(16.dp))
        Column {
            Text(user.displayName, style = MaterialTheme.typography.bodyLarge)
            Text(
                if (user.isOnline) "Online" else "Offline",
                color = if (user.isOnline) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}
