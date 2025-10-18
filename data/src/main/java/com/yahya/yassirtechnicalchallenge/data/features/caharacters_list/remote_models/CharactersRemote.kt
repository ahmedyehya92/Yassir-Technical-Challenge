package com.yahya.yassirtechnicalchallenge.data.features.caharacters_list.remote_models

import com.google.gson.annotations.SerializedName
import com.yahya.yassirtechnicalchallenge.data.features.caharacters_list.ui_models.CharacterModel
import com.yahya.yassirtechnicalchallenge.data.features.caharacters_list.ui_models.CharactersListModel
import com.yahya.yassirtechnicalchallenge.data.features.caharacters_list.ui_models.InfoModel

data class CharacterRemote (
    @SerializedName("id")
    val id: Int,
    @SerializedName("name")
    val name: String,
    @SerializedName("image")
    val imagePath: String,
    @SerializedName("status")
    val status: String,
    @SerializedName("species")
    val species: String,
)

data class CharactersListRemote (
    @SerializedName("info")
    val info: InfoRemote,
    @SerializedName("results")
    val results: List<CharacterRemote>,
)

data class InfoRemote (
    @SerializedName("count")
    val count: Int,
    @SerializedName("pages")
    val pages: Int,
    @SerializedName("next")
    val next: String?,
)

fun CharacterRemote.asDomainEntity() = CharacterModel(
    id = id,
    name = name,
    imagePath = imagePath,
    status = status,
    species = species,
)

fun InfoRemote.asDomainEntity() = InfoModel(
    count = count,
    pages = pages,
    next = next != null
)


/*fun CharactersListRemote.asDomainEntity() = CharactersListModel(
    info = info.asDomainEntity(),
    results = results.map { it.asDomainEntity() },
)*/

fun CharactersListRemote?.asDomainEntity(): CharactersListModel {
    return this?.let {
        CharactersListModel(
            info = info.asDomainEntity(),
            results = results.map { it.asDomainEntity() },
        )
    } ?: CharactersListModel(
        info = InfoModel(count = 0, pages = 0, next = false),
        results = emptyList()
    )
}