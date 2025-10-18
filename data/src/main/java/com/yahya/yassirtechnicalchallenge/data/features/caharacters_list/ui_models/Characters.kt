package com.yahya.yassirtechnicalchallenge.data.features.caharacters_list.ui_models

import com.google.gson.annotations.SerializedName

data class CharacterModel (
    val id: Int,
    val name: String,
    val imagePath: String,
    val status: String,
    val species: String,
)

data class CharactersListModel (
    val info: InfoModel,
    val results: List<CharacterModel>,
)

data class InfoModel (
    val count: Int,
    val pages: Int,
    val next: Boolean?,
)