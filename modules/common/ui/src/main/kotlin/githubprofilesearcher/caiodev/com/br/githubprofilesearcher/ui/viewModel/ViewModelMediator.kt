package githubprofilesearcher.caiodev.com.br.githubprofilesearcher.ui.viewModel

import kotlinx.coroutines.flow.StateFlow

interface ViewModelMediator<T> {
    val uiState: StateFlow<T>
}
