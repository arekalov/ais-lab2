package com.arekalov

/**
 * Парсер входных данных пользователя
 * Обрабатывает строки формата: "бюджет: 500, тип кузова: Sedan, статус: currently"
 */
class InputParser {
    
    /**
     * Парсит строку с параметрами поиска
     */
    fun parseInput(input: String): UserPreferences {
        val preferences = UserPreferences()
        
        if (input.isBlank()) return preferences
        
        val parts = input.split(",").map { it.trim() }
        
        for (part in parts) {
            if (!part.contains(":")) continue
            
            val (key, value) = part.split(":", limit = 2).map { it.trim().lowercase() }
            
            parseKeyValue(key, value, preferences)
        }
        
        return preferences
    }
    
    /**
     * Обработка пары ключ-значение
     */
    private fun parseKeyValue(key: String, value: String, preferences: UserPreferences) {
        when {
            // Максимальная цена
            InputKeywords.MAX_PRICE_KEYS.any { key.contains(it) } -> {
                preferences.maxPrice = value.toIntOrNull()
            }
            // Минимальная цена
            InputKeywords.MIN_PRICE_KEYS.any { key.contains(it) } -> {
                preferences.minPrice = value.toIntOrNull()
            }
            // Цена (по умолчанию максимальная)
            InputKeywords.PRICE_KEYS.any { key.contains(it) } -> {
                preferences.maxPrice = value.toIntOrNull()
            }
            // Тип кузова
            InputKeywords.BODY_TYPE_KEYS.any { key.contains(it) } -> {
                preferences.bodyType = value.replaceFirstChar { it.uppercase() }
            }
            // Статус производства
            InputKeywords.STATUS_KEYS.any { key.contains(it) } -> {
                preferences.productionStatus = parseProductionStatus(value)
            }
            // Максимальная мощность
            InputKeywords.MAX_POWER_KEYS.any { key.contains(it) } -> {
                preferences.maxPower = value.toIntOrNull()
            }
            // Минимальная мощность
            InputKeywords.MIN_POWER_KEYS.any { key.contains(it) } -> {
                preferences.minPower = value.toIntOrNull()
            }
            // Мощность (по умолчанию минимальная)
            InputKeywords.POWER_KEYS.any { key.contains(it) } -> {
                preferences.minPower = value.toIntOrNull()
            }
            // Минимальный год
            InputKeywords.MIN_YEAR_KEYS.any { key.contains(it) } -> {
                preferences.minYear = value.toIntOrNull()
            }
            // Максимальный год
            InputKeywords.MAX_YEAR_KEYS.any { key.contains(it) } -> {
                preferences.maxYear = value.toIntOrNull()
            }
            // Год (по умолчанию минимальный)
            InputKeywords.YEAR_KEYS.any { key.contains(it) } -> {
                preferences.minYear = value.toIntOrNull()
            }
        }
    }
    
    /**
     * Парсинг статуса производства
     */
    private fun parseProductionStatus(value: String): String? {
        return when {
            InputKeywords.STATUS_CURRENT_KEYS.any { value.contains(it) } -> Constants.CURRENTLY_PRODUCED
            InputKeywords.STATUS_REMOVED_KEYS.any { value.contains(it) } -> Constants.REMOVED_FROM_PRODUCTION
            else -> null
        }
    }
    
    /**
     * Парсинг ответа да/нет
     */
    fun parseYesNo(input: String): Boolean? {
        val normalized = input.trim().lowercase()
        return when {
            InputKeywords.YES_KEYS.any { normalized == it } -> true
            InputKeywords.NO_KEYS.any { normalized == it } -> false
            else -> null
        }
    }
}

