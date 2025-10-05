package com.arekalov

import java.io.File
import kotlin.system.exitProcess

/**
 * Точка входа в приложение
 * Лабораторная работа 2 - Система поддержки принятия решений
 * @author Rekalov Artem
 */
fun main() {
    // Проверка наличия файла онтологии
    val owlFile = File(Constants.ONTOLOGY_FILE)
    if (!owlFile.exists()) {
        println(String.format(Strings.ERROR_FILE_NOT_FOUND, owlFile.name))
        exitProcess(1)
    }
    
    // Инициализация компонентов
    val formatter = OutputFormatter()
    val ontologyService = OntologyService(owlFile)
    val inputParser = InputParser()
    val system = CarRecommendationSystem(ontologyService, inputParser, formatter)
    
    // Вывод заголовка
    println(formatter.formatHeader())
    println()
    
    // Вывод статистики
    system.showStatistics()
    
    // Приветствие
    println(Strings.WELCOME_MESSAGE)
    println(Strings.WELCOME_SUBTITLE)
    println()
    
    // Выбор режима работы
    println(Strings.MODE_SELECTION)
    println(Strings.MODE_1)
    println(Strings.MODE_2)
    print(Strings.MODE_PROMPT)
    val mode = readln().trim()
    println()
    
    // Сбор предпочтений в зависимости от режима
    val preferences = when (mode) {
        "1" -> system.collectPreferencesStepByStep()
        "2" -> system.collectPreferencesQuickInput()
        else -> {
            println(Strings.ERROR_INVALID_MODE)
            print(Strings.QUICK_INPUT_PROMPT)
            val input = readln().trim()
            inputParser.parseInput(input)
        }
    }
    
    // Поиск и вывод рекомендаций
    system.findAndDisplayRecommendations(preferences)
    
    // Завершение
    println()
    println(Strings.THANK_YOU)
}

