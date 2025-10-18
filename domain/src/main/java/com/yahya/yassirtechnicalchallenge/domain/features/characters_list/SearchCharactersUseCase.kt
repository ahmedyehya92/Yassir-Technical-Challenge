package com.yahya.yassirtechnicalchallenge.domain.features.characters_list

import androidx.paging.PagingData
import com.yahya.yassirtechnicalchallenge.data.features.caharacters_list.repository.ICharactersListRepository
import com.yahya.yassirtechnicalchallenge.domain.base.UseCaseResult
import com.yahya.yassirtechnicalchallenge.data.features.caharacters_list.ui_models.CharacterModel
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

/**
 * Use case for searching characters by name
 */
class SearchCharactersUseCase @Inject constructor(
    private val repository: ICharactersListRepository,
) {
    suspend operator fun invoke(query: String): UseCaseResult<Flow<PagingData<CharacterModel>>> {
        return UseCaseResult.Success(
            repository.searchCharacters(query)
        )
    }
}


