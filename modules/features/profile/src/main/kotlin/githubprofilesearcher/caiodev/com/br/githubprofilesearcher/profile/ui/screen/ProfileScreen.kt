package githubprofilesearcher.caiodev.com.br.githubprofilesearcher.profile.ui.screen

import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import githubprofilesearcher.caiodev.com.br.githubprofilesearcher.profile.ui.viewModel.ProfileMediator
import githubprofilesearcher.caiodev.com.br.githubprofilesearcher.ui.feature.profile.uiState.ProfileUIState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

// private val viewModel by koinViewModel<ProfileViewModel>()

@Composable
fun ProfileScreen(profileMediator: ProfileMediator) {
    val uiState = profileMediator.uiState.collectAsState().value
    uiState

    Button(
        modifier = Modifier,
        onClick = { profileMediator.getData("caiodev") },
    ) {
        Text("ABC")
    }
}

@Preview
@Composable
private fun ProfileScreenPreview() {
    val stateFlow = MutableStateFlow(ProfileUIState()).asStateFlow()
    ProfileScreen(
        object : ProfileMediator {
            override val uiState = stateFlow

            override fun getData(profile: String) {}
        },
    )
}
