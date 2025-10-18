package com.yahya.yassirtechnicalchallenge.domain.features.characters_list

import androidx.paging.PagingData
import com.yahya.yassirtechnicalchallenge.data.features.caharacters_list.repository.ICharactersListRepository
import com.yahya.yassirtechnicalchallenge.domain.base.UseCaseResult
import com.yahya.yassirtechnicalchallenge.data.features.caharacters_list.ui_models.CharacterModel
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetCharactersUseCase @Inject constructor(
    private val repository: ICharactersListRepository,
) {
    suspend operator fun invoke(
    ): UseCaseResult<Flow<PagingData<CharacterModel>>> {
        return UseCaseResult.Success(
            repository.getPagingCharacters(
        ))
    }
}