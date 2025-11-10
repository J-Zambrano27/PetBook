package com.example.petbook.ui.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.petbook.data.DataSourceResult
import com.example.petbook.data.Pet
import com.example.petbook.data.PetRepository
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

// Represents the permanent state of the screen
data class PetListUiState(
    val pets: List<Pet> = emptyList(),
    val isLoading: Boolean = false
)

// Represents one-time events
sealed class UiEvent {
    data class ShowSnackbar(val message: String) : UiEvent()
}

class PetListViewModel(private val repository: PetRepository) : ViewModel() {

    private val _uiState = MutableStateFlow(PetListUiState())
    val uiState: StateFlow<PetListUiState> = _uiState

    private val _eventFlow = MutableSharedFlow<UiEvent>()
    val eventFlow = _eventFlow.asSharedFlow()

    private val _dataSource = MutableStateFlow("pets.json")
    val dataSource: StateFlow<String> = _dataSource

    init {
        // Collect updates from the repository's flow and update the UI state
        viewModelScope.launch {
            repository.petsFlow.collect { pets ->
                _uiState.update { it.copy(pets = pets) }
            }
        }
        // Trigger the initial load
        loadPets()
    }

    fun selectDataSource(fileName: String) {
        _dataSource.value = fileName
        loadPets()
    }

    fun loadPets() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            when (repository.loadPets(_dataSource.value)) {
                is DataSourceResult.Success -> {
                    _eventFlow.emit(UiEvent.ShowSnackbar("La lista de mascotas se cargó con éxito"))
                }
                is DataSourceResult.Error -> {
                    _eventFlow.emit(UiEvent.ShowSnackbar("Error al cargar las mascotas"))
                }
            }
            _uiState.update { it.copy(isLoading = false) }
        }
    }
}

class PetListViewModelFactory(private val repository: PetRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(PetListViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return PetListViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}