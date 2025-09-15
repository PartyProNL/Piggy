package me.partypronl.piggy.login

import android.content.Context
import androidx.activity.compose.LocalActivity
import androidx.biometric.BiometricManager
import androidx.biometric.BiometricPrompt
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.core.content.ContextCompat
import androidx.fragment.app.FragmentActivity

class BiometricsVerifier(
    private val context: Context,
    private val activity: FragmentActivity,
    private val onResult: (Boolean) -> Unit,
) {

    private val executor = ContextCompat.getMainExecutor(context)

    private val prompt = BiometricPrompt(
        activity,
        executor,
        object : BiometricPrompt.AuthenticationCallback() {
            override fun onAuthenticationSucceeded(result: BiometricPrompt.AuthenticationResult) {
                super.onAuthenticationSucceeded(result)
                onResult(true)
            }

            override fun onAuthenticationFailed() {
                super.onAuthenticationFailed()
                onResult(false)
            }

            override fun onAuthenticationError(errorCode: Int, errString: CharSequence) {
                super.onAuthenticationError(errorCode, errString)
                onResult(false)
            }
        }
    )

    private val promptInfo = BiometricPrompt.PromptInfo.Builder()
        .setTitle("Biometric login")
        .setSubtitle("Use your biometrics to login")
        .setNegativeButtonText("Cancel")
        .build()

    fun verifyBiometrics() {
        if (!isBiometricAvailable()) {
            onResult(true)
            return
        }

        prompt.authenticate(promptInfo)
    }

    private fun isBiometricAvailable(): Boolean {
        val biometricManager = BiometricManager.from(context)
        return when (biometricManager.canAuthenticate(BiometricManager.Authenticators.BIOMETRIC_STRONG)) {
            BiometricManager.BIOMETRIC_SUCCESS -> true
            else -> false
        }
    }
}

@Composable
fun rememberBiometricsVerifier(onResult: (Boolean) -> Unit): BiometricsVerifier {
    val context = LocalContext.current
    val activity = LocalActivity.current as FragmentActivity
    return remember { BiometricsVerifier(context, activity, onResult) }
}
