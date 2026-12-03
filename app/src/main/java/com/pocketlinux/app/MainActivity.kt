package com.pocketlinux.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Activity
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.Folder
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Lan
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Monitor
import androidx.compose.material.icons.filled.Package
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Terminal
import androidx.compose.material.icons.filled.Wifi
import androidx.compose.material.icons.filled.SmartToy
import androidx.compose.material.icons.filled.Storage
import androidx.compose.material.icons.filled.Cloud
import androidx.compose.material.icons.filled.AccountTree
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberDrawerState
import androidx.compose.material3.lightColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch

private data class AppDestination(
    val title: String,
    val subtitle: String,
    val icon: ImageVector
)

private val destinations = listOf(
    AppDestination("Dashboard", "Kali environment overview", Icons.Default.Home),
    AppDestination("Linux Systems", "Kali ARM64 environment", Icons.Default.Storage),
    AppDestination("Terminal", "Interactive shell sessions", Icons.Default.Terminal),
    AppDestination("Desktop", "XFCE and optional LXQt", Icons.Default.Monitor),
    AppDestination("Packages", "Kali APT package manager", Icons.Default.Package),
    AppDestination("File Manager", "Linux and permitted Android files", Icons.Default.Folder),
    AppDestination("Code Editor", "Edit and run development projects", Icons.Default.Code),
    AppDestination("Git Manager", "Repositories and version control", Icons.Default.AccountTree),
    AppDestination("Local Servers", "Local development services", Icons.Default.Cloud),
    AppDestination("SSH Remote", "Secure remote administration", Icons.Default.Lan),
    AppDestination("System Monitor", "Android and Linux resource metrics", Icons.Default.Activity),
    AppDestination("Security Workspace", "Authorized assessment projects", Icons.Default.Security),
    AppDestination("AI Assistant", "Explain, plan, and review commands", Icons.Default.SmartToy),
    AppDestination("Settings", "Appearance and environment preferences", Icons.Default.Settings)
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            var darkTheme by remember { mutableStateOf(false) }
            MaterialTheme(
                colorScheme = if (darkTheme) darkColorScheme() else lightColorScheme()
            ) {
                PocketLinuxApp(
                    darkTheme = darkTheme,
                    onThemeChange = { darkTheme = it }
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun PocketLinuxApp(
    darkTheme: Boolean,
    onThemeChange: (Boolean) -> Unit
) {
    var selected by remember { mutableStateOf("Dashboard") }
    var mode by remember { mutableStateOf("No-Root") }
    var showRootInfo by remember { mutableStateOf(false) }
    var terminalCommand by remember { mutableStateOf("whoami") }
    var terminalMessage by remember {
        mutableStateOf("Kali runtime is not installed yet. No command has been executed.")
    }
    val drawerState = rememberDrawerState(DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            androidx.compose.material3.ModalDrawerSheet {
                Text(
                    "PocketLinux",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(20.dp)
                )
                Text(
                    "KALI LINUX • ANDROID",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.padding(horizontal = 20.dp)
                )
                Divider(modifier = Modifier.padding(vertical = 12.dp))
                LazyColumn {
                    items(destinations) { destination ->
                        NavigationDrawerItem(
                            label = { Text(destination.title) },
                            selected = selected == destination.title,
                            icon = { Icon(destination.icon, contentDescription = null) },
                            onClick = {
                                selected = destination.title
                                scope.launch { drawerState.close() }
                            },
                            modifier = Modifier.padding(horizontal = 12.dp)
                        )
                    }
                }
            }
        }
    ) {
        Scaffold(
            contentWindowInsets = WindowInsets(0),
            topBar = {
                TopAppBar(
                    title = {
                        Column {
                            Text("PocketLinux", fontWeight = FontWeight.Bold)
                            Text(
                                selected,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    },
                    navigationIcon = {
                        IconButton(onClick = { scope.launch { drawerState.open() } }) {
                            Icon(Icons.Default.Menu, contentDescription = "Open navigation")
                        }
                    }
                )
            }
        ) { padding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
            ) {
                when (selected) {
                    "Dashboard" -> DashboardScreen(
                        mode = mode,
                        onModeChange = {
                            if (it == "Root") showRootInfo = true else mode = it
                        },
                        onNavigate = { selected = it }
                    )
                    "Terminal" -> TerminalScreen(
                        command = terminalCommand,
                        onCommandChange = { terminalCommand = it },
                        message = terminalMessage,
                        onPreview = {
                            terminalMessage = "Runtime unavailable: command was not executed. Install the Kali environment in a future runtime milestone."
                        }
                    )
                    "Settings" -> SettingsScreen(
                        darkTheme = darkTheme,
                        onThemeChange = onThemeChange
                    )
                    else -> FeatureScreen(
                        destination = destinations.first { it.title == selected },
                        mode = mode,
                        onOpenTerminal = { selected = "Terminal" }
                    )
                }
            }
        }
    }

    if (showRootInfo) {
        AlertDialog(
            onDismissRequest = { showRootInfo = false },
            title = { Text("Root mode is not enabled yet") },
            text = {
                Text(
                    "Root mode will only become available after a supported su backend, device compatibility checks, and per-operation approval are implemented. Your phone has not been changed."
                )
            },
            confirmButton = {
                Button(onClick = {
                    showRootInfo = false
                    mode = "No-Root"
                }) { Text("Continue with No-Root") }
            }
        )
    }
}

@Composable
private fun DashboardScreen(
    mode: String,
    onModeChange: (String) -> Unit,
    onNavigate: (String) -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
                shape = RoundedCornerShape(24.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("KALI LINUX WORKSTATION", style = MaterialTheme.typography.labelMedium)
                    Text("Linux in your pocket.", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
                    Text("Manage a Kali Linux ARM64 environment from your Android phone.")
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        ModeChip("No-Root", mode == "No-Root") { onModeChange("No-Root") }
                        ModeChip("Root", mode == "Root") { onModeChange("Root") }
                    }
                    Text("Selected mode: $mode", style = MaterialTheme.typography.labelMedium)
                    Button(onClick = { onNavigate("Terminal") }, modifier = Modifier.fillMaxWidth()) {
                        Icon(Icons.Default.Terminal, contentDescription = null)
                        Spacer(Modifier.width(8.dp))
                        Text("Open Terminal")
                    }
                }
            }
        }
        item {
            Text("Workspace", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
        }
        items(destinations.filter { it.title != "Dashboard" }.chunked(2)) { pair ->
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                pair.forEach { destination ->
                    Card(
                        onClick = { onNavigate(destination.title) },
                        modifier = Modifier.weight(1f),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer)
                    ) {
                        Column(
                            Modifier.padding(14.dp).height(104.dp),
                            verticalArrangement = Arrangement.SpaceBetween
                        ) {
                            Icon(destination.icon, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                            Column {
                                Text(destination.title, fontWeight = FontWeight.SemiBold)
                                Text(destination.subtitle, style = MaterialTheme.typography.labelSmall, maxLines = 1)
                            }
                        }
                    }
                }
                if (pair.size == 1) Spacer(Modifier.weight(1f))
            }
        }
        item {
            Card {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text("Environment status", fontWeight = FontWeight.Bold)
                    Text("Not installed", color = MaterialTheme.colorScheme.error)
                    Text(
                        "CPU, RAM, storage, and Kali process metrics will appear after the runtime and monitoring engines are implemented.",
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
        }
        item { Spacer(Modifier.height(16.dp)) }
    }
}

@Composable
private fun ModeChip(label: String, selected: Boolean, onClick: () -> Unit) {
    OutlinedButton(onClick = onClick) {
        Text(if (selected) "✓ $label" else label)
    }
}

@Composable
private fun TerminalScreen(
    command: String,
    onCommandChange: (String) -> Unit,
    message: String,
    onPreview: () -> Unit
) {
    Column(
        Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Text("Terminal session", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
        Surface(
            color = MaterialTheme.colorScheme.surfaceContainerHighest,
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier.weight(1f).fillMaxWidth()
        ) {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text("pocketlinux • Kali ARM64", color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.SemiBold)
                Text("$ $command", style = MaterialTheme.typography.bodyMedium)
                Text(message, style = MaterialTheme.typography.bodySmall)
                Spacer(Modifier.weight(1f))
                Text("Runtime status: not provisioned", style = MaterialTheme.typography.labelSmall)
            }
        }
        OutlinedTextField(
            value = command,
            onValueChange = onCommandChange,
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Command preview") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Ascii)
        )
        Button(onClick = onPreview, modifier = Modifier.fillMaxWidth(), enabled = command.isNotBlank()) {
            Text("Preview command")
        }
        Text(
            "Safety: this M1 screen does not execute shell commands. Real execution is scheduled for M2–M3.",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun FeatureScreen(
    destination: AppDestination,
    mode: String,
    onOpenTerminal: () -> Unit
) {
    Column(
        Modifier.fillMaxSize().padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Icon(destination.icon, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(42.dp))
        Text(destination.title, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
        Text(destination.subtitle, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Card {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Implementation status", fontWeight = FontWeight.Bold)
                Text("UI foundation")
                Text("This screen is part of the M1 navigation foundation. Its real Linux integration will be implemented in its assigned milestone.")
                Text("Selected execution mode: $mode", style = MaterialTheme.typography.labelMedium)
            }
        }
        OutlinedButton(onClick = onOpenTerminal) {
            Icon(Icons.Default.Terminal, contentDescription = null)
            Spacer(Modifier.width(8.dp))
            Text("Open terminal screen")
        }
    }
}

@Composable
private fun SettingsScreen(
    darkTheme: Boolean,
    onThemeChange: (Boolean) -> Unit
) {
    Column(
        Modifier.fillMaxSize().padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("Appearance", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
        SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
            SegmentedButton(
                selected = !darkTheme,
                onClick = { onThemeChange(false) },
                shape = SegmentedButtonDefaults.itemShape(index = 0, count = 2)
            ) { Text("Light") }
            SegmentedButton(
                selected = darkTheme,
                onClick = { onThemeChange(true) },
                shape = SegmentedButtonDefaults.itemShape(index = 1, count = 2)
            ) { Text("Dark") }
        }
        Text("Theme changes are functional in this UI foundation. System theme support and persistent preferences will be added during M1 completion.")
    }
}
