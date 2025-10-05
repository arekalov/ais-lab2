package com.arekalov

/**
 * Форматирование вывода информации о рекомендациях
 */
class OutputFormatter {
    
    /**
     * Форматировать список рекомендаций
     */
    fun formatRecommendations(cars: List<CarInfo>): String {
        if (cars.isEmpty()) {
            return Strings.NO_RESULTS
        }
        
        val sb = StringBuilder()
        sb.appendLine("${Strings.FOUND_CARS}${cars.size}")
        sb.appendLine(Strings.SEPARATOR_LONG)
        
        cars.forEachIndexed { index, car ->
            sb.append(formatCarCard(index + 1, car))
            sb.appendLine(Strings.SEPARATOR_SHORT)
        }
        
        return sb.toString()
    }
    
    /**
     * Форматировать карточку автомобиля
     */
    private fun formatCarCard(number: Int, car: CarInfo): String {
        val sb = StringBuilder()
        
        sb.appendLine("$number. ${Strings.FIELD_MODEL}${car.name}")
        
        car.bodyType?.let { 
            sb.appendLine("${Strings.FIELD_BODY_TYPE}$it") 
        }
        
        car.productionStatus?.let {
            val status = if (it == Constants.CURRENTLY_PRODUCED) {
                Strings.STATUS_IN_PRODUCTION
            } else {
                Strings.STATUS_REMOVED
            }
            sb.appendLine("${Strings.FIELD_STATUS}$status")
        }
        
        car.price?.let { 
            sb.appendLine("${Strings.FIELD_PRICE}${formatNumber(it)}${Strings.UNIT_THOUSAND_RUB}") 
        }
        
        car.power?.let { 
            sb.appendLine("${Strings.FIELD_POWER}${formatNumber(it)}${Strings.UNIT_HORSEPOWER}") 
        }
        
        car.startYear?.let { year ->
            val endYear = car.endYear?.toInt() ?: Constants.CURRENT_YEAR_MARKER
            val yearStr = if (endYear == Constants.CURRENT_YEAR_MARKER) {
                "${year.toInt()}${Strings.CURRENT_TIME_MARKER}"
            } else {
                "${year.toInt()} - $endYear"
            }
            sb.appendLine("${Strings.FIELD_PRODUCTION_YEARS}$yearStr")
        }
        
        return sb.toString()
    }
    
    /**
     * Форматировать дополнительные рекомендации
     */
    fun formatAdditionalRecommendations(cars: List<CarInfo>): String {
        if (cars.isEmpty()) return ""
        
        val sb = StringBuilder()
        sb.appendLine()
        sb.appendLine(Strings.RECOMMENDATIONS_TITLE)
        
        // Автомобили в производстве
        val currentProduced = cars.filter { it.productionStatus == Constants.CURRENTLY_PRODUCED }
        if (currentProduced.isNotEmpty()) {
            sb.appendLine("${Strings.CURRENT_PRODUCED_PREFIX}${currentProduced.joinToString(", ") { it.name }}")
            sb.appendLine(Strings.CURRENT_PRODUCED_HINT)
        }
        
        // Самый доступный
        val cheapest = cars.minByOrNull { it.price ?: Double.MAX_VALUE }
        cheapest?.let {
            it.price?.let { price ->
                sb.appendLine("${Strings.CHEAPEST_PREFIX}${it.name} (${formatNumber(price)}${Strings.UNIT_THOUSAND_RUB})")
            }
        }
        
        // Самый мощный
        val mostPowerful = cars.maxByOrNull { it.power ?: 0.0 }
        mostPowerful?.let {
            it.power?.let { power ->
                sb.appendLine("${Strings.MOST_POWERFUL_PREFIX}${it.name} (${formatNumber(power)}${Strings.UNIT_HORSEPOWER})")
            }
        }
        
        // Современные модели
        val newest = cars.filter { (it.endYear ?: 0.0).toInt() == Constants.CURRENT_YEAR_MARKER }
        if (newest.isNotEmpty()) {
            sb.appendLine("${Strings.NEWEST_PREFIX}${newest.joinToString(", ") { it.name }}")
        }
        
        return sb.toString()
    }
    
    /**
     * Форматировать статистику
     */
    fun formatStatistics(stats: Map<String, Any>): String {
        return """
            |${Strings.STATS_TITLE}
            |${Strings.STATS_TOTAL}${stats["total"]}
            |${Strings.STATS_CURRENT}${stats["currentlyProduced"]}
            |${Strings.STATS_REMOVED}${stats["removed"]}
            |${Strings.STATS_AVG_PRICE}${formatDouble(stats["avgPrice"] as Double)}${Strings.UNIT_THOUSAND_RUB}
            |${Strings.STATS_AVG_POWER}${formatDouble(stats["avgPower"] as Double)}${Strings.UNIT_HORSEPOWER}
        """.trimMargin()
    }
    
    /**
     * Форматировать число (без десятичных знаков)
     */
    private fun formatNumber(value: Double): String {
        return String.format("%.0f", value)
    }
    
    /**
     * Форматировать число (с двумя десятичными знаками)
     */
    private fun formatDouble(value: Double): String {
        return String.format("%.2f", value)
    }
    
    /**
     * Форматировать заголовок приложения
     */
    fun formatHeader(): String {
        return """
            |${Strings.SEPARATOR_LONG}
            |  ${Strings.APP_TITLE}
            |  ${Strings.APP_SUBTITLE}
            |  ${Strings.APP_AUTHOR}
            |${Strings.SEPARATOR_LONG}
        """.trimMargin()
    }
}

