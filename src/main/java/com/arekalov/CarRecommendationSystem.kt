package com.arekalov

/**
 * Главный класс системы рекомендаций автомобилей
 */
class CarRecommendationSystem(
    private val ontologyService: OntologyService,
    private val inputParser: InputParser,
    private val outputFormatter: OutputFormatter
) {
    
    /**
     * Получить и вывести статистику
     */
    fun showStatistics() {
        val stats = ontologyService.getStatistics()
        println(outputFormatter.formatStatistics(stats))
        println()
    }
    
    /**
     * Собрать предпочтения в пошаговом режиме
     */
    fun collectPreferencesStepByStep(): UserPreferences {
        val preferences = UserPreferences()
        
        println(Strings.STEP_BY_STEP_INTRO)
        println(Strings.STEP_BY_STEP_SKIP)
        println()
        
        // Тип кузова
        print(Strings.Q_BODY_TYPE)
        val bodyInput = readln().trim()
        if (bodyInput.isNotBlank()) {
            preferences.bodyType = bodyInput.replaceFirstChar { it.uppercase() }
        }
        
        // Статус производства
        print(Strings.Q_PRODUCTION_STATUS)
        val statusInput = readln().trim().lowercase()
        val yesNo = inputParser.parseYesNo(statusInput)
        preferences.productionStatus = when (yesNo) {
            true -> Constants.CURRENTLY_PRODUCED
            false -> Constants.REMOVED_FROM_PRODUCTION
            null -> null
        }
        
        // Минимальная цена
        print(Strings.Q_MIN_PRICE)
        preferences.minPrice = readln().toIntOrNull()
        
        // Максимальная цена
        print(Strings.Q_MAX_PRICE)
        preferences.maxPrice = readln().toIntOrNull()
        
        // Минимальная мощность
        print(Strings.Q_MIN_POWER)
        preferences.minPower = readln().toIntOrNull()
        
        // Максимальная мощность
        print(Strings.Q_MAX_POWER)
        preferences.maxPower = readln().toIntOrNull()
        
        // Минимальный год
        print(Strings.Q_MIN_YEAR)
        preferences.minYear = readln().toIntOrNull()
        
        // Максимальный год (только если указан минимальный)
        if (preferences.minYear != null) {
            print(Strings.Q_MAX_YEAR)
            preferences.maxYear = readln().toIntOrNull()
        }
        
        return preferences
    }
    
    /**
     * Собрать предпочтения в режиме быстрого ввода
     */
    fun collectPreferencesQuickInput(): UserPreferences {
        println(Strings.QUICK_INPUT_INTRO)
        println()
        println(Strings.QUICK_INPUT_EXAMPLES)
        print(Strings.QUICK_INPUT_PROMPT)
        val input = readln().trim()
        return inputParser.parseInput(input)
    }
    
    /**
     * Найти и вывести рекомендации
     */
    fun findAndDisplayRecommendations(preferences: UserPreferences) {
        println()
        println(Strings.SEARCHING)
        println()
        
        val results = ontologyService.findCars(preferences)
        
        // Основные результаты
        println(outputFormatter.formatRecommendations(results))
        
        // Дополнительные рекомендации
        if (results.isNotEmpty()) {
            println(outputFormatter.formatAdditionalRecommendations(results))
        }
    }
}

