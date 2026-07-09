package com.pdm0126.a00404425rankeuca20.data.repository

import com.pdm0126.a00404425rankeuca20.data.database.dao.OptionDao
import com.pdm0126.a00404425rankeuca20.data.database.entities.toModel
import com.pdm0126.a00404425rankeuca20.data.model.Option
import com.pdm0126.a00404425rankeuca20.data.model.toEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class OptionRepositoryImpl(
    private val optionDao: OptionDao
) : OptionRepository {

    override fun getOptions(questionId: Int): Flow<List<Option>> {
        return optionDao.getOptionsForQuestion(questionId).map { entities ->
            entities.map { it.toModel() }
        }
    }

    override suspend fun addOption(name: String, imageUrl: String, questionId: Int) {
        val option = Option(name = name, imageUrl = imageUrl, questionId = questionId)
        optionDao.insertOption(option.toEntity())
    }

    override suspend fun deleteOption(option: Option) {
        optionDao.deleteOption(option.toEntity())
    }
}