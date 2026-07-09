package com.pdm0126.a00404425rankeuca20.data

import android.content.Context
import com.pdm0126.a00404425rankeuca20.data.database.AppDatabase
import com.pdm0126.a00404425rankeuca20.data.repository.QuestionOfflineFirstRepository
import com.pdm0126.a00404425rankeuca20.data.repository.QuestionOfflineFirstRepositoryImpl

class AppProvider(context: Context) {


    private val appDatabase = AppDatabase.getDatabase(context)
    private val questionDao = appDatabase.questionDao()
    private val optionDao = appDatabase.optionDao()


    private val questionOfflineFirstRepository: QuestionOfflineFirstRepository =
        QuestionOfflineFirstRepositoryImpl(
            questionDao = questionDao,
            optionDao = optionDao
        )


    fun provideQuestionRepository(): QuestionOfflineFirstRepository {
        return questionOfflineFirstRepository
    }
}