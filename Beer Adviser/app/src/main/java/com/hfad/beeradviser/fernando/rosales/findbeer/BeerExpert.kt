package com.hfad.beeradviser.fernando.rosales.findbeer

class BeerExpert {
    fun getBeer(color:String) : List<String> {
        return when (color){
            "amber" -> listOf("Jack Amber", "Red Moose")
            else -> listOf("Jail Pale Ale", "Gout Stout")
        }
    }
}