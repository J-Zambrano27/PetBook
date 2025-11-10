package com.example.petbook.ui.add

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.petbook.data.Pet
import com.example.petbook.data.PetRepository

class AddPetViewModel(private val repository: PetRepository) : ViewModel() {

    fun addPet(nombre: String, tipo: String, edad: Int) {
        val newPet = Pet(id = 0, nombre = nombre, tipo = tipo, edad = edad) // id will be replaced by repository
        repository.addPet(newPet)
    }
}

class AddPetViewModelFactory(private val repository: PetRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(AddPetViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return AddPetViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}