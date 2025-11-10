package com.example.petbook.data

import android.content.Context
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.serialization.decodeFromString
import kotlinx.serialization.json.Json
import java.io.IOException

// Sealed class to represent the result of a data source operation
sealed class DataSourceResult<out T> {
    data class Success<out T>(val data: T) : DataSourceResult<T>()
    data class Error(val exception: Exception) : DataSourceResult<Nothing>()
}

class PetRepository(private val context: Context) {

    // The single source of truth for the pet list, exposed as a Flow.
    private val _petsFlow = MutableStateFlow<List<Pet>>(emptyList())
    val petsFlow: StateFlow<List<Pet>> = _petsFlow.asStateFlow()

    fun loadPets(fileName: String): DataSourceResult<Unit> { // Return Unit, result is communicated via flow
        return try {
            val jsonString = context.assets.open(fileName).bufferedReader().use { it.readText() }
            val loadedPets = Json.decodeFromString<List<Pet>>(jsonString)
            _petsFlow.value = loadedPets // Update the flow with the new list
            DataSourceResult.Success(Unit)
        } catch (e: IOException) {
            _petsFlow.value = emptyList() // On error, emit an empty list
            DataSourceResult.Error(e)
        }
    }

    // getPets() is now obsolete, consumers should collect petsFlow

    fun getPetById(id: Int): Pet? {
        // Find the pet in the current value of the flow
        return _petsFlow.value.find { it.id == id }
    }

    fun addPet(pet: Pet) {
        // Update the flow by adding the new pet to the current list
        val newId = (_petsFlow.value.maxOfOrNull { it.id } ?: 0) + 1
        _petsFlow.update { currentPets ->
            currentPets + pet.copy(id = newId)
        }
    }
}
