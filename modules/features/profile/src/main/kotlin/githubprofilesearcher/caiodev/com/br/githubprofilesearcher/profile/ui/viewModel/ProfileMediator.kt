package githubprofilesearcher.caiodev.com.br.githubprofilesearcher.profile.ui.viewModel

import githubprofilesearcher.caiodev.com.br.githubprofilesearcher.ui.feature.profile.uiState.ProfileUIState
import githubprofilesearcher.caiodev.com.br.githubprofilesearcher.ui.viewModel.ViewModelMediator
import kotlinx.coroutines.flow.StateFlow

interface ProfileMediator : ViewModelMediator<ProfileUIState> {
    override val uiState: StateFlow<ProfileUIState>
    fun getData(profile: String)
}
