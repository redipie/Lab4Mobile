package com.example.lab4mobile.data

import androidx.annotation.StringRes
import androidx.annotation.DrawableRes
import com.example.lab4mobile.R

enum class CityIcon {
    Home,
    Categories,
    Museums,
    Cafes,
    Parks,
    Family,
    Shopping,
    About,
    Settings,
    Place
}

data class Recommendation(
    val id: String,
    @param:StringRes val titleRes: Int,
    @param:StringRes val descriptionRes: Int,
    val icon: CityIcon,
    @param:DrawableRes val imageRes: Int
)

data class Category(
    val id: String,
    @param:StringRes val titleRes: Int,
    @param:StringRes val descriptionRes: Int,
    val icon: CityIcon,
    val recommendations: List<Recommendation>
)

object KaliningradCityData {
    val categories: List<Category> = listOf(
        Category(
            id = "museums",
            titleRes = R.string.category_museums_title,
            descriptionRes = R.string.category_museums_description,
            icon = CityIcon.Museums,
            recommendations = listOf(
                Recommendation(
                    id = "ocean",
                    titleRes = R.string.place_ocean_title,
                    descriptionRes = R.string.place_ocean_description,
                    icon = CityIcon.Museums,
                    imageRes = R.drawable.place_ocean
                ),
                Recommendation(
                    id = "amber",
                    titleRes = R.string.place_amber_title,
                    descriptionRes = R.string.place_amber_description,
                    icon = CityIcon.Museums,
                    imageRes = R.drawable.place_amber
                ),
                Recommendation(
                    id = "cathedral",
                    titleRes = R.string.place_cathedral_title,
                    descriptionRes = R.string.place_cathedral_description,
                    icon = CityIcon.Museums,
                    imageRes = R.drawable.place_cathedral
                ),
                Recommendation(
                    id = "friedland",
                    titleRes = R.string.place_friedland_title,
                    descriptionRes = R.string.place_friedland_description,
                    icon = CityIcon.Museums,
                    imageRes = R.drawable.place_friedland
                )
            )
        ),
        Category(
            id = "cafes",
            titleRes = R.string.category_cafes_title,
            descriptionRes = R.string.category_cafes_description,
            icon = CityIcon.Cafes,
            recommendations = listOf(
                Recommendation(
                    id = "croissant",
                    titleRes = R.string.place_croissant_title,
                    descriptionRes = R.string.place_croissant_description,
                    icon = CityIcon.Cafes,
                    imageRes = R.drawable.place_croissant
                ),
                Recommendation(
                    id = "britannica",
                    titleRes = R.string.place_britannica_title,
                    descriptionRes = R.string.place_britannica_description,
                    icon = CityIcon.Cafes,
                    imageRes = R.drawable.place_britannica
                ),
                Recommendation(
                    id = "port_o",
                    titleRes = R.string.place_porto_title,
                    descriptionRes = R.string.place_porto_description,
                    icon = CityIcon.Cafes,
                    imageRes = R.drawable.place_porto
                ),
                Recommendation(
                    id = "madam",
                    titleRes = R.string.place_madam_title,
                    descriptionRes = R.string.place_madam_description,
                    icon = CityIcon.Cafes,
                    imageRes = R.drawable.place_madam
                )
            )
        ),
        Category(
            id = "parks",
            titleRes = R.string.category_parks_title,
            descriptionRes = R.string.category_parks_description,
            icon = CityIcon.Parks,
            recommendations = listOf(
                Recommendation(
                    id = "central_park",
                    titleRes = R.string.place_central_park_title,
                    descriptionRes = R.string.place_central_park_description,
                    icon = CityIcon.Parks,
                    imageRes = R.drawable.place_central_park
                ),
                Recommendation(
                    id = "upper_pond",
                    titleRes = R.string.place_upper_pond_title,
                    descriptionRes = R.string.place_upper_pond_description,
                    icon = CityIcon.Parks,
                    imageRes = R.drawable.place_upper_pond
                ),
                Recommendation(
                    id = "yuzhny",
                    titleRes = R.string.place_yuzhny_title,
                    descriptionRes = R.string.place_yuzhny_description,
                    icon = CityIcon.Parks,
                    imageRes = R.drawable.place_yuzhny
                ),
                Recommendation(
                    id = "botanical",
                    titleRes = R.string.place_botanical_title,
                    descriptionRes = R.string.place_botanical_description,
                    icon = CityIcon.Parks,
                    imageRes = R.drawable.place_botanical
                )
            )
        ),
        Category(
            id = "family",
            titleRes = R.string.category_family_title,
            descriptionRes = R.string.category_family_description,
            icon = CityIcon.Family,
            recommendations = listOf(
                Recommendation(
                    id = "zoo",
                    titleRes = R.string.place_zoo_title,
                    descriptionRes = R.string.place_zoo_description,
                    icon = CityIcon.Family,
                    imageRes = R.drawable.place_zoo
                ),
                Recommendation(
                    id = "yunost",
                    titleRes = R.string.place_yunost_title,
                    descriptionRes = R.string.place_yunost_description,
                    icon = CityIcon.Family,
                    imageRes = R.drawable.place_yunost
                ),
                Recommendation(
                    id = "planetarium",
                    titleRes = R.string.place_planetarium_title,
                    descriptionRes = R.string.place_planetarium_description,
                    icon = CityIcon.Family,
                    imageRes = R.drawable.place_planetarium
                ),
                Recommendation(
                    id = "puppet",
                    titleRes = R.string.place_puppet_title,
                    descriptionRes = R.string.place_puppet_description,
                    icon = CityIcon.Family,
                    imageRes = R.drawable.place_puppet
                )
            )
        ),
        Category(
            id = "shopping",
            titleRes = R.string.category_shopping_title,
            descriptionRes = R.string.category_shopping_description,
            icon = CityIcon.Shopping,
            recommendations = listOf(
                Recommendation(
                    id = "europe",
                    titleRes = R.string.place_europe_title,
                    descriptionRes = R.string.place_europe_description,
                    icon = CityIcon.Shopping,
                    imageRes = R.drawable.place_europe
                ),
                Recommendation(
                    id = "plaza",
                    titleRes = R.string.place_plaza_title,
                    descriptionRes = R.string.place_plaza_description,
                    icon = CityIcon.Shopping,
                    imageRes = R.drawable.place_plaza
                ),
                Recommendation(
                    id = "baltia",
                    titleRes = R.string.place_baltia_title,
                    descriptionRes = R.string.place_baltia_description,
                    icon = CityIcon.Shopping,
                    imageRes = R.drawable.place_baltia
                ),
                Recommendation(
                    id = "akropol",
                    titleRes = R.string.place_akropol_title,
                    descriptionRes = R.string.place_akropol_description,
                    icon = CityIcon.Shopping,
                    imageRes = R.drawable.place_akropol
                )
            )
        )
    )

    fun categoryById(categoryId: String): Category? = categories.firstOrNull { it.id == categoryId }

    fun recommendationById(categoryId: String, recommendationId: String): Recommendation? {
        return categoryById(categoryId)?.recommendations?.firstOrNull { it.id == recommendationId }
    }
}
