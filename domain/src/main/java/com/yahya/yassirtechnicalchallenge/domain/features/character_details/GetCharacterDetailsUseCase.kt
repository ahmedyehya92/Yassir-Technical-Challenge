package com.yahya.yassirtechnicalchallenge.domain.features.character_details

import com.yahya.yassirtechnicalchallenge.data.features.caharacters_list.repository.ICharactersListRepository
import com.yahya.yassirtechnicalchallenge.data.features.caharacters_list.ui_models.CharacterModel
import javax.inject.Inject

/**
 * Use case for fetching character details by ID
 */
class GetCharacterDetailsUseCase @Inject constructor(
    private val repository: ICharactersListRepository
) {
    suspend operator fun invoke(characterId: Int): CharacterModel? {
        return repository.getCharacterById(characterId)
    }
}


