package com.pdm0126.a00404425rankeuca20.ui.options

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.pdm0126.a00404425rankeuca20.Rankeuca20Application
import com.pdm0126.a00404425rankeuca20.data.model.Option
import com.pdm0126.a00404425rankeuca20.data.repository.QuestionOfflineFirstRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class OptionsViewModel(
    private val questionRepository: QuestionOfflineFirstRepository,
    private val questionId: Int
) : ViewModel() {


    val options: StateFlow<List<Option>> =
        questionRepository.getOptions(questionId)
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5_000),
                initialValue = emptyList()
            )



    fun addOption(name: String, imageUrl: String = "") {
        viewModelScope.launch {
            try {
                questionRepository.addOption(name, imageUrl, questionId)
            } catch (e: Exception) {
                e.printStackTrace()

            }
        }
    }

    fun deleteOption(option: Option) {
        viewModelScope.launch {
            try {
                questionRepository.deleteOption(option)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }


    companion object {
        fun provideFactory(questionId: Int) = viewModelFactory {
            initializer {
                val app = this[APPLICATION_KEY] as Rankeuca20Application
                OptionsViewModel(
                    questionRepository = app.appProvider.provideQuestionRepository(),
                    questionId = questionId
                )
            }
        }
    }
}