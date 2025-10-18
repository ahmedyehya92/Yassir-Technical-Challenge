package com.yahya.yassirtechnicalchallenge.data.features.caharacters_list.datasource.paging

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.yahya.yassirtechnicalchallenge.data.base.Status
import com.yahya.yassirtechnicalchallenge.data.features.caharacters_list.datasource.remote.ICharactersRemoteDataSource
import com.yahya.yassirtechnicalchallenge.data.features.caharacters_list.ui_models.CharacterModel
import com.yahya.yassirtechnicalchallenge.data.utils.PAGING_STARTING_PAGE_INDEX
import javax.inject.Inject

class CharactersPagingSource @Inject constructor(
    private val charactersRemoteDataSource: ICharactersRemoteDataSource
) {

    inner class CharactersPaging(
        private val searchQuery: String? = null
    ) : PagingSource<Int, CharacterModel>() {

        override fun getRefreshKey(state: PagingState<Int, CharacterModel>): Int? {
            return state.anchorPosition
        }

        override suspend fun load(params: LoadParams<Int>): LoadResult<Int, CharacterModel> {
            return try {
                val currentPage = params.key ?: PAGING_STARTING_PAGE_INDEX
                val resourceCharacters = if (searchQuery.isNullOrBlank()) {
                    charactersRemoteDataSource.getCharactersList(page = currentPage)
                } else {
                    charactersRemoteDataSource.searchCharacters(page = currentPage, name = searchQuery)
                }

                when (resourceCharacters.status) {
                    Status.SUCCESS -> {
                        val characters = resourceCharacters.data?.results
                        if (characters.isNullOrEmpty() || characters.size < PAGING_STARTING_PAGE_INDEX){
                            LoadResult.Page(
                                data = listOf(),
                                prevKey = if (currentPage == 1) null else currentPage - 1,
                                nextKey = null
                            )
                        }
                        else {
                            LoadResult.Page(
                                data = characters,
                                prevKey = if (currentPage == PAGING_STARTING_PAGE_INDEX) null else currentPage - 1,
                                nextKey = currentPage + 1
                            )
                        }

                    }
                    Status.ERROR -> {
                        throw Exception(resourceCharacters.errorEntity?.errorMessage.toString())
                    }
                    else -> {
                        LoadResult.Invalid()
                    }
                }

            } catch (exception: Exception) {
                return LoadResult.Error(exception)
            }
        }
    }

    fun getCharacters(): CharactersPaging {
        return CharactersPaging()
    }

    fun getCharactersWithSearch(query: String): CharactersPaging {
        return CharactersPaging(query)
    }
}