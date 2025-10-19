package com.yahya.yassirtechnicalchallenge.domain.features.characters_list

import androidx.paging.PagingData
import com.yahya.yassirtechnicalchallenge.data.features.caharacters_list.repository.ICharactersListRepository
import com.yahya.yassirtechnicalchallenge.domain.base.UseCaseResult
import com.yahya.yassirtechnicalchallenge.data.features.caharacters_list.ui_models.CharacterModel
import com.yahya.yassirtechnicalchallenge.domain.base.IValidationError
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import javax.inject.Inject

/**
 * Error interface for searching characters
 */

sealed interface SearchCharacterError : IValidationError {
    data object LongQuery : SearchCharacterError
    data object EmptyQuery : SearchCharacterError
}


/**
 * Use case for searching characters by name
 */
class SearchCharactersUseCase @Inject constructor(
    private val repository: ICharactersListRepository,
) {
    suspend operator fun invoke(query: String?): UseCaseResult<Flow<PagingData<CharacterModel>>> {
        return when {
            query.isNullOrBlank() -> UseCaseResult.Success(repository.getPagingCharacters())
            query.isEmpty() -> UseCaseResult.ValidationError(SearchCharacterError.EmptyQuery)
            query.length > MAX_QUERY_LENGTH -> UseCaseResult.ValidationError(SearchCharacterError.LongQuery)
            else -> UseCaseResult.Success(repository.searchCharacters(query))
        }
    }

    private companion object {
        const val MAX_QUERY_LENGTH = 20
    }
}


