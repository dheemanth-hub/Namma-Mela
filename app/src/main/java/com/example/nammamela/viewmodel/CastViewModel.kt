package com.example.nammamela.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.nammamela.data.database.NammaMelaDatabase
import com.example.nammamela.data.model.CastMember
import com.example.nammamela.data.repository.CastRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * ViewModel for the Cast Screen and Cast Management.
 * Manages cast member list and CRUD operations for managers.
 */
class CastViewModel(application: Application) : AndroidViewModel(application) {

    private val database = NammaMelaDatabase.getDatabase(application)
    private val castRepository = CastRepository(database.castDao())

    // ─── Cast Members List ───
    private val _castMembers = MutableStateFlow<List<CastMember>>(emptyList())
    val castMembers: StateFlow<List<CastMember>> = _castMembers.asStateFlow()

    // ─── Loading & Operation State ───
    private val _isLoading = MutableStateFlow(true)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _isOperationPending = MutableStateFlow(false)
    val isOperationPending: StateFlow<Boolean> = _isOperationPending.asStateFlow()

    init {
        loadCastMembers()
    }

    /** Load cast members for the featured play (playId = 1) */
    private fun loadCastMembers() {
        viewModelScope.launch {
            _isLoading.value = true
            castRepository.getCastByPlayId(1).collect { members ->
                _castMembers.value = members
                _isLoading.value = false
            }
        }
    }

    /** Get a specific cast member by ID */
    fun getCastMemberById(castId: Int) = castRepository.getCastMemberById(castId)

    /** Add a new cast member */
    fun addCastMember(castMember: CastMember, onComplete: () -> Unit) {
        viewModelScope.launch {
            _isOperationPending.value = true
            castRepository.insertCastMember(castMember)
            _isOperationPending.value = false
            onComplete()
        }
    }

    /** Update an existing cast member */
    fun updateCastMember(castMember: CastMember, onComplete: () -> Unit) {
        viewModelScope.launch {
            _isOperationPending.value = true
            castRepository.updateCastMember(castMember)
            _isOperationPending.value = false
            onComplete()
        }
    }

    /** Delete a cast member */
    fun deleteCastMember(castMember: CastMember, onComplete: () -> Unit) {
        viewModelScope.launch {
            _isOperationPending.value = true
            castRepository.deleteCastMember(castMember)
            _isOperationPending.value = false
            onComplete()
        }
    }
}
