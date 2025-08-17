package com.example.bankingapp.domain

data class Profile(
    var profileName: String="",
    var profileImage: String="",
    var totalbalance: String="",
    var income: String="",
    var outcome: String="",
    var banner: String="",
    var friend: ArrayList<Friend> = ArrayList(),
    var transaction: ArrayList<Transction> = ArrayList()
)
data class Friend(
  var  imageUrl: String="",
    var name: String=""
)
data class Transction(
    var  imageUri: String="",
    var name: String="",
    var date: String="",
    var amount: String=""
)
