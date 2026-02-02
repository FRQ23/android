package com.hfad.beeradviser.fernando.rosales.findbeer

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import android.widget.Spinner
import android.widget.TextView


class FindBeerActivity : AppCompatActivity() {
    private val expert = BeerExpert()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_find_beer)
    }
    //Call the button when gets clicked

    fun onClickFindBeer(view: View){

        val brands: TextView = findViewById(R.id.brands)
        val color: Spinner = findViewById(R.id.color)

        val beerType = color.selectedItem.toString()

        val recommendations: List<String> = expert.getBeer(beerType)

        val brandsFormatted = recommendations.joinToString("\n")

        brands.text = brandsFormatted

    }
}
