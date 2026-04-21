package com.friendradar.app

import android.Manifest
import android.app.Activity
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
import androidx.core.content.ContextCompat
import com.friendradar.app.auth.AuthViewModel
import com.friendradar.app.auth.AuthViewModelFactory
import com.friendradar.app.data.UserProfile
import com.friendradar.app.nearby.NearbyViewModel
import com.friendradar.app.nearby.NearbyViewModelFactory
import com.friendradar.app.ui.screens.LoginScreen
import com.friendradar.app.ui.screens.RadarScreen
import com.friendradar.app.ui.theme.FriendRadarTheme
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInOptions
import com.google.android.gms.common.api.ApiException

class MainActivity : ComponentActivity() {

    private val authViewModel: AuthViewModel by viewModels {
        AuthViewModelFactory((application as FriendRadarApp).userRepository)
    }

    private val nearbyViewModel: NearbyViewModel by viewModels {
        val app = application as FriendRadarApp
        NearbyViewModelFactory(app.nearbyDiscoveryEngine, app.bleAdvertiser, app.bleScanner)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            FriendRadarTheme {
                FriendRadarRoot(
                    authViewModel = authViewModel,
                    nearbyViewModel = nearbyViewModel
                )
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        nearbyViewModel.stopDiscovery()
    }
}

private fun blePermissions(): Array<String> {
    return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
        arrayOf(
            Manifest.permission.BLUETOOTH_SCAN,
            Manifest.permission.BLUETOOTH_ADVERTISE,
            Manifest.permission.BLUETOOTH_CONNECT,
            Manifest.permission.ACCESS_FINE_LOCATION
        )
    } else {
        arrayOf(
            Manifest.permission.BLUETOOTH,
            Manifest.permission.BLUETOOTH_ADMIN,
            Manifest.permission.ACCESS_FINE_LOCATION
        )
    }
}

private fun hasAllPermissions(activity: Activity): Boolean {
    return blePermissions().all {
        ContextCompat.checkSelfPermission(activity, it) == PackageManager.PERMISSION_GRANTED
    }
}

@Composable
fun FriendRadarRoot(
    authViewModel: AuthViewModel,
    nearbyViewModel: NearbyViewModel
) {
    val currentUser by authViewModel.currentUser.collectAsState()
    val isProcessing by authViewModel.isProcessing.collectAsState()
    val nearbyUsers by nearbyViewModel.nearbyUsers.collectAsState()
    val isScanning by nearbyViewModel.isScanning.collectAsState()

    val context = LocalContext.current
    val activity = context as Activity

    val gso = GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
        .requestEmail()
        .build()

    val googleSignInClient = GoogleSignIn.getClient(context, gso)

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestMultiplePermissions()
    ) { grants ->
        val allGranted = grants.values.all { it }
        if (allGranted) {
            currentUser?.let { user ->
                nearbyViewModel.startDiscovery(user.id, user.displayName)
            }
        } else {
            Toast.makeText(context, "Bluetooth permissions required for discovery", Toast.LENGTH_SHORT).show()
        }
    }

    val signInLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartActivityForResult()
    ) { result ->
        val task = GoogleSignIn.getSignedInAccountFromIntent(result.data)
        try {
            val account = task.getResult(ApiException::class.java)
            val id = account.id ?: account.email ?: return@rememberLauncherForActivityResult
            val displayName = account.displayName ?: account.email ?: id
            val email = account.email ?: ""
            authViewModel.onSignedIn(
                UserProfile(id = id, displayName = displayName, email = email)
            )
        } catch (e: ApiException) {
            Toast.makeText(context, "Google sign-in failed: ${e.statusCode}", Toast.LENGTH_LONG).show()
        }
    }

    LaunchedEffect(currentUser) {
        val user = currentUser ?: return@LaunchedEffect
        if (hasAllPermissions(activity)) {
            nearbyViewModel.startDiscovery(user.id, user.displayName)
        } else {
            permissionLauncher.launch(blePermissions())
        }
    }

    if (currentUser == null) {
        LoginScreen(
            isProcessing = isProcessing,
            onSignInClick = { signInLauncher.launch(googleSignInClient.signInIntent) }
        )
    } else {
        RadarScreen(
            currentUser = currentUser!!,
            nearbyUsers = nearbyUsers,
            isScanning = isScanning,
            onSignOutClick = {
                nearbyViewModel.stopDiscovery()
                googleSignInClient.signOut()
                authViewModel.signOut()
            },
            onSimulateClick = { nearbyViewModel.simulateDemoUser() }
        )
    }
}
