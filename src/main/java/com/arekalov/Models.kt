package com.arekalov

/**
 * Предпочтения пользователя для поиска автомобиля
 */
data class UserPreferences(
    var bodyType: String? = null,
    var productionStatus: String? = null,
    var minPrice: Int? = null,
    var maxPrice: Int? = null,
    var minPower: Int? = null,
    var maxPower: Int? = null,
    var minYear: Int? = null,
    var maxYear: Int? = null
)

/**
 * Информация об автомобиле
 */
data class CarInfo(
    val name: String,
    val bodyType: String?,
    val productionStatus: String?,
    val price: Double?,
    val power: Double?,
    val startYear: Double?,
    val endYear: Double?
)

