package com.example.bmitracker

import java.io.Serializable

data class ProfileModel(
    var profileName: String = "",
    var profileImahe: String = "",
    var totalbalance: String = "",
    var income: String = "",
    var outcome: String = "",
    var banner: String = "",
    var friends: ArrayList<Friend> = arrayListOf(),
    var transactions: ArrayList<Transction> = arrayListOf()
) : Serializable

data class Friend(
    var imageUrl: String = "",
    var name: String = ""
)

data class Transction(
    var imageUrl: String = "",
    var name: String = "",
    var data: String = "",
    var amount: String = ""
)