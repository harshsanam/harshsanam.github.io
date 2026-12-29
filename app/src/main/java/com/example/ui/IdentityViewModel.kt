package com.example.ui

import androidx.lifecycle.ViewModel
import com.example.data.ContentFormat
import com.example.data.EditorialEntry
import com.example.data.IdentityRepository
import com.example.data.IdentityTab
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class IdentityUiState(
    val selectedTab: IdentityTab = IdentityTab.HOME,
    val selectedFormatFilter: ContentFormat? = null,
    val expandedDomainIndex: String? = "01",
    val selectedArticle: EditorialEntry? = null,
    val selectedSeoArtifactId: String = "json_ld",
    val isAboutSheetVisible: Boolean = false,
)

class IdentityViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(IdentityUiState())
    val uiState: StateFlow<IdentityUiState> = _uiState.asStateFlow()

    val filteredArticles: List<EditorialEntry>
        get() {
            val filter = _uiState.value.selectedFormatFilter
            return if (filter == null) {
                IdentityRepository.editorialEntries
            } else {
                IdentityRepository.editorialEntries.filter { it.format == filter }
            }
        }

    fun selectTab(tab: IdentityTab) {
        _uiState.update { it.copy(selectedTab = tab, selectedArticle = null) }
    }

    fun selectFormatFilter(format: ContentFormat?) {
        _uiState.update { current ->
            val next = if (current.selectedFormatFilter == format) null else format
            current.copy(selectedFormatFilter = next)
        }
    }

    fun toggleDomain(index: String) {
        _uiState.update { current ->
            current.copy(expandedDomainIndex = if (current.expandedDomainIndex == index) null else index)
        }
    }

    fun openArticle(article: EditorialEntry) {
        _uiState.update { it.copy(selectedArticle = article) }
    }

    fun closeArticle() {
        _uiState.update { it.copy(selectedArticle = null) }
    }

    fun selectSeoArtifact(artifactId: String) {
        _uiState.update { it.copy(selectedSeoArtifactId = artifactId) }
    }

    fun showAboutOverlay(visible: Boolean) {
        _uiState.update { it.copy(isAboutSheetVisible = visible) }
    }
}
