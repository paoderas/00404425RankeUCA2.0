package com.pdm0126.a00404425rankeuca20.ui.questions

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.pdm0126.a00404425rankeuca20.Rankeuca20Application
import com.pdm0126.a00404425rankeuca20.data.api.dtos.VotoItemDto
import com.pdm0126.a00404425rankeuca20.data.model.Question
import com.pdm0126.a00404425rankeuca20.data.repository.QuestionOfflineFirstRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class QuestionsViewModel(
    private val questionRepository: QuestionOfflineFirstRepository
) : ViewModel() {

    val questions: StateFlow<List<Question>> =
        questionRepository.getQuestions()
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5_000),
                initialValue = emptyList()
            )

    private val _isRefreshing = MutableStateFlow(false)
    val isRefreshing: StateFlow<Boolean> = _isRefreshing.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    private val _seleccionesUsuario = MutableStateFlow<Map<Int, Int>>(emptyMap())
    val seleccionesUsuario: StateFlow<Map<Int, Int>> = _seleccionesUsuario.asStateFlow()

    private val _mostrarResultados = MutableStateFlow(false)
    val mostrarResultados: StateFlow<Boolean> = _mostrarResultados.asStateFlow()

    init {
        refresh()
    }

    fun refresh() {
        viewModelScope.launch {
            _error.value = null
            _isRefreshing.value = true
            try {
                questionRepository.refreshCuestionario()
            } catch (e: Exception) {
                if (questions.value.isEmpty()) {
                    _error.value = "Sin conexión y sin datos locales disponibles"
                }
                e.printStackTrace()
            } finally {
                _isRefreshing.value = false
            }
        }
    }

    fun seleccionarOpcion(questionId: Int, optionId: Int) {
        _seleccionesUsuario.value = _seleccionesUsuario.value + (questionId to optionId)
    }

    fun enviarCuestionarioCompletado(onVotoExitoso: () -> Unit) {
        val mapaActual = _seleccionesUsuario.value

        val listaVotosDto = mapaActual.map { (qId, oId) ->
            VotoItemDto(questionId = qId, optionId = oId)
        }

        if (listaVotosDto.isEmpty()) {
            _error.value = "Debes responder al menos una pregunta antes de votar."
            return
        }

        viewModelScope.launch {
            _isRefreshing.value = true
            _error.value = null
            try {
                questionRepository.enviarVotoMasivo(listaVotosDto)
                _mostrarResultados.value = true
                onVotoExitoso()
            } catch (e: Exception) {
                _error.value = "Error al enviar tus votos: ${e.localizedMessage}"
            } finally {
                _isRefreshing.value = false
            }
        }
    }

    fun regresarACuestionario() {
        _seleccionesUsuario.value = emptyMap()
        _mostrarResultados.value = false
    }

    fun addQuestion(title: String) {
        viewModelScope.launch {
            try {
                questionRepository.addQuestion(title)
            } catch (e: Exception) {
                _error.value = "No se pudo crear la pregunta. Revisa tu conexión."
            }
        }
    }

    fun deleteQuestion(question: Question) {
        viewModelScope.launch {
            try {
                questionRepository.deleteQuestion(question)
            } catch (e: Exception) {
                _error.value = "No se pudo borrar la pregunta en el servidor."
            }
        }
    }

    companion object {
        val Factory = viewModelFactory {
            initializer {
                val app = this[APPLICATION_KEY] as Rankeuca20Application
                QuestionsViewModel(app.appProvider.provideQuestionRepository())
            }
        }
    }
}