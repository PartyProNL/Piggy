package me.partypronl.piggy.login

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import me.partypronl.piggy.R
import me.partypronl.piggy.generic.PiggyTopBar
import me.partypronl.piggy.navigation.RootNavGraph
import me.partypronl.piggy.presentation.login.LoginEvents
import me.partypronl.piggy.presentation.login.LoginNavigation
import me.partypronl.piggy.presentation.login.LoginViewModel
import me.partypronl.piggy.presentation.login.model.LoginUIState
import me.partypronl.piggy.presentation.util.EventFlow
import me.partypronl.piggy.util.CollectEvents
import org.koin.androidx.compose.koinViewModel

@Composable
fun LoginScreen(
    navController: NavController,
    modifier: Modifier = Modifier,
    viewModel: LoginViewModel = koinViewModel(),
) {
    val uiState by viewModel.uiState.collectAsState()
    viewModel.navigation.HandleNavigation(navController)

    val biometricsVerifier = rememberBiometricsVerifier(viewModel::onBiometricsResult)
    viewModel.events.HandleEvents(biometricsVerifier)

    Content(
        uiState = uiState,
        onClickContinue = viewModel::onContinueClicked,
        modifier = modifier,
    )
}

@Composable
private fun Content(
    uiState: LoginUIState,
    onClickContinue: () -> Unit,
    modifier: Modifier = Modifier,
) = Scaffold(
    topBar = { PiggyTopBar() },
    modifier = modifier,
) { innerPadding ->
    Column(
        modifier = Modifier
            .padding(horizontal = 16.dp, vertical = 40.dp)
            .padding(innerPadding),
    ) {
        Header()

        Text(text = "Has failed? ${uiState.hasFailed}")

        Button(onClick = onClickContinue) {
            Text(
                text = if (uiState.hasFailed) {
                    "Try again"
                } else {
                    "Continue"
                }
            )
        }
    }
}

@Composable
private fun Header(
    modifier: Modifier = Modifier,
) = Column(
    verticalArrangement = Arrangement.spacedBy(8.dp),
    modifier = modifier,
) {
    Text(
        text = stringResource(R.string.biometrics_login_title),
        style = MaterialTheme.typography.titleLarge,
        color = MaterialTheme.colorScheme.onSurface,
    )

    Text(
        text = stringResource(R.string.biometrics_login_subtitle),
        style = MaterialTheme.typography.bodyLarge,
        color = MaterialTheme.colorScheme.inverseOnSurface,
    )
}

@Composable
private fun EventFlow<LoginNavigation>.HandleNavigation(
    navController: NavController,
) = CollectEvents {
    when (it) {
        is LoginNavigation.OpenHome -> navController.navigate(RootNavGraph.Home) {
            popUpTo(0) { inclusive = true }
        }
    }
}

@Composable
private fun EventFlow<LoginEvents>.HandleEvents(
    biometricsVerifier: BiometricsVerifier,
) = CollectEvents {
    when (it) {
        is LoginEvents.StartBiometricsVerification -> {
            biometricsVerifier.verifyBiometrics()
        }
    }
}
