package me.partypronl.piggy.login

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.BlurredEdgeTreatment
import androidx.compose.ui.draw.blur
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import me.partypronl.piggy.R
import me.partypronl.piggy.generic.PiggyTopBar
import me.partypronl.piggy.generic.button.PiggyButton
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
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .padding(horizontal = 16.dp, vertical = 40.dp)
            .padding(innerPadding),
    ) {
        Header(
            hasFailed = uiState.hasFailed,
            modifier = Modifier.fillMaxWidth(),
        )

        StatusIndicator(
            hasFailed = uiState.hasFailed,
            modifier = Modifier.padding(top = 160.dp),
        )

        Spacer(modifier = Modifier.weight(1F))

        PiggyButton(
            onClick = onClickContinue,
            modifier = Modifier.fillMaxWidth(),
            text = if (!uiState.hasFailed) {
                stringResource(R.string.biometrics_login_continue)
            } else {
                stringResource(R.string.biometrics_login_retry)
            },
            icon = if (!uiState.hasFailed) {
                R.drawable.ic_arrow_right
            } else {
                R.drawable.ic_retry
            },
        )
    }
}

@Composable
private fun Header(
    hasFailed: Boolean,
    modifier: Modifier = Modifier,
) = Column(
    verticalArrangement = Arrangement.spacedBy(8.dp),
    modifier = modifier,
) {
    Text(
        style = MaterialTheme.typography.titleLarge,
        color = MaterialTheme.colorScheme.onSurface,
        text = if (!hasFailed) {
            stringResource(R.string.biometrics_login_title)
        } else {
            stringResource(R.string.biometrics_login_failed_title)
        },
    )

    Text(
        style = MaterialTheme.typography.bodyLarge,
        color = MaterialTheme.colorScheme.inverseOnSurface,
        text = if (!hasFailed) {
            stringResource(R.string.biometrics_login_subtitle)
        } else {
            stringResource(R.string.biometrics_login_failed_subtitle)
        },
    )
}

@Composable
private fun StatusIndicator(
    hasFailed: Boolean,
    modifier: Modifier = Modifier,
) = Box(
    modifier = modifier,
    contentAlignment = Alignment.Center,
) {
    Box(
        modifier = Modifier
            .blur(
                radius = 100.dp,
                edgeTreatment = BlurredEdgeTreatment.Unbounded,
            )
            .background(
                shape = CircleShape,
                color = if (!hasFailed) {
                    MaterialTheme.colorScheme.primaryContainer
                } else {
                    MaterialTheme.colorScheme.errorContainer
                },
            )
            .size(158.dp)
    )

    Icon(
        painter = painterResource(R.drawable.ic_fingerprint),
        modifier = Modifier.size(64.dp),
        contentDescription = if (!hasFailed) {
            stringResource(R.string.biometrics_login_icon_alt)
        } else {
            stringResource(R.string.biometrics_login_failed_icon_alt)
        },
        tint = if (!hasFailed) {
            MaterialTheme.colorScheme.onPrimaryContainer
        } else {
            MaterialTheme.colorScheme.onErrorContainer
        },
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
