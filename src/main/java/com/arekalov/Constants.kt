package com.arekalov

/**
 * Константы и строковые значения для системы рекомендаций
 */
object Constants {
    // Файлы
    const val ONTOLOGY_FILE = "autovaz_rekalov.owl"
    
    // Онтология
    const val ONTOLOGY_NAMESPACE = "http://www.semanticweb.org/arekalov/ontologies/2025/8/autovaz_rekalov#"
    const val VAZ_CAR_CLASS = "VazCar"
    
    // Object Properties
    const val BODY_TYPE_PROPERTY = "bodyType"
    const val PRODUCTION_STATUS_PROPERTY = "productionStatus"
    
    // Data Properties
    const val PRICE_PROPERTY = "price"
    const val POWER_PROPERTY = "power"
    const val START_YEAR_PROPERTY = "startYear"
    const val END_YEAR_PROPERTY = "endYear"
    
    // Production Status Values
    const val CURRENTLY_PRODUCED = "CurrentlyProduced"
    const val REMOVED_FROM_PRODUCTION = "RemovedFromProduction"
    
    // Специальные значения
    const val CURRENT_YEAR_MARKER = 9999
}

object Strings {
    // Заголовки
    const val APP_TITLE = "СИСТЕМА РЕКОМЕНДАЦИЙ ПО ВЫБОРУ АВТОМОБИЛЯ ВАЗ"
    const val APP_SUBTITLE = "Основана на онтологии базы знаний АвтоВАЗ"
    const val APP_AUTHOR = "Лабораторная работа 2 - Rekalov Artem"
    
    // Приветствие
    const val WELCOME_MESSAGE = "Добро пожаловать в систему подбора автомобиля ВАЗ!"
    const val WELCOME_SUBTITLE = "Я помогу вам выбрать автомобиль на основе ваших предпочтений."
    
    // Режимы работы
    const val MODE_SELECTION = "Выберите режим работы:"
    const val MODE_1 = "  1 - Пошаговый диалог (интерактивный выбор параметров)"
    const val MODE_2 = "  2 - Быстрый ввод (одна строка с параметрами)"
    const val MODE_PROMPT = "Ваш выбор (1/2): "
    
    // Пошаговый диалог
    const val STEP_BY_STEP_INTRO = "Ответьте на несколько вопросов о ваших предпочтениях."
    const val STEP_BY_STEP_SKIP = "(Можете пропустить вопрос, нажав Enter)"
    
    const val Q_BODY_TYPE = "1. Какой тип кузова вы предпочитаете? (Sedan/Hatchback/SUV/Universal): "
    const val Q_PRODUCTION_STATUS = "2. Интересуют только автомобили в производстве? (да/нет/не важно): "
    const val Q_MIN_PRICE = "3. Какой у вас бюджет? (минимальная цена в тыс. руб., Enter если не важно): "
    const val Q_MAX_PRICE = "4. Максимальная цена? (в тыс. руб., Enter если не важно): "
    const val Q_MIN_POWER = "5. Минимальная мощность? (в л.с., Enter если не важно): "
    const val Q_MAX_POWER = "6. Максимальная мощность? (в л.с., Enter если не важно): "
    const val Q_MIN_YEAR = "7. Интересует конкретный период производства? (минимальный год, Enter если не важно): "
    const val Q_MAX_YEAR = "8. Максимальный год производства? (Enter если не важно): "
    
    // Быстрый ввод
    const val QUICK_INPUT_INTRO = "Введите ваши предпочтения в одну строку через запятую."
    const val QUICK_INPUT_EXAMPLES = """
Примеры:
  бюджет: 500, тип кузова: Sedan, статус: currently
  минимальная цена: 200, максимальная цена: 600, мощность: 80
  тип кузова: Hatchback, минимальная мощность: 70, статус: removed
"""
    const val QUICK_INPUT_PROMPT = "Ваш запрос: "
    
    // Поиск
    const val SEARCHING = "Поиск автомобилей по вашим критериям..."
    
    // Результаты
    const val NO_RESULTS = "К сожалению, автомобилей по вашим критериям не найдено. Попробуйте изменить параметры поиска."
    const val FOUND_CARS = "Найдено автомобилей: "
    
    // Рекомендации
    const val RECOMMENDATIONS_TITLE = "ДОПОЛНИТЕЛЬНЫЕ РЕКОМЕНДАЦИИ:"
    const val CURRENT_PRODUCED_PREFIX = "• Автомобили в производстве: "
    const val CURRENT_PRODUCED_HINT = "  (легче найти в салонах и сервисных центрах)"
    const val CHEAPEST_PREFIX = "• Самый доступный вариант: "
    const val MOST_POWERFUL_PREFIX = "• Самый мощный: "
    const val NEWEST_PREFIX = "• Современные модели: "
    
    // Статистика
    const val STATS_TITLE = "Статистика по базе данных:"
    const val STATS_TOTAL = "  Всего автомобилей: "
    const val STATS_CURRENT = "  В производстве: "
    const val STATS_REMOVED = "  Снято с производства: "
    const val STATS_AVG_PRICE = "  Средняя цена: "
    const val STATS_AVG_POWER = "  Средняя мощность: "
    
    // Завершение
    const val THANK_YOU = "Спасибо за использование системы рекомендаций!"
    
    // Ошибки
    const val ERROR_FILE_NOT_FOUND = "Ошибка: файл онтологии '%s' не найден!"
    const val ERROR_INVALID_MODE = "Неверный выбор, использую режим быстрого ввода."
    
    // Единицы измерения
    const val UNIT_THOUSAND_RUB = " тыс. руб."
    const val UNIT_HORSEPOWER = " л.с."
    
    // Форматирование
    val SEPARATOR_LONG = "=".repeat(80)
    val SEPARATOR_SHORT = "-".repeat(80)
    
    // Статусы производства (русские)
    const val STATUS_IN_PRODUCTION = "В производстве"
    const val STATUS_REMOVED = "Снят с производства"
    
    // Поля карточки автомобиля
    const val FIELD_MODEL = "Модель: "
    const val FIELD_BODY_TYPE = "   Тип кузова: "
    const val FIELD_STATUS = "   Статус: "
    const val FIELD_PRICE = "   Цена: "
    const val FIELD_POWER = "   Мощность: "
    const val FIELD_PRODUCTION_YEARS = "   Годы производства: "
    const val CURRENT_TIME_MARKER = " - н.в."
}

object InputKeywords {
    // Тип кузова
    val BODY_TYPE_KEYS = listOf("тип кузова", "body type", "кузов")
    
    // Цена
    val MAX_PRICE_KEYS = listOf("максимальный бюджет", "max price", "максимальная цена")
    val MIN_PRICE_KEYS = listOf("минимальный бюджет", "min price", "минимальная цена")
    val PRICE_KEYS = listOf("бюджет", "budget", "цена", "price")
    
    // Статус
    val STATUS_KEYS = listOf("статус", "status")
    val STATUS_CURRENT_KEYS = listOf("currently", "производится", "текущий")
    val STATUS_REMOVED_KEYS = listOf("removed", "снят", "старый")
    
    // Мощность
    val MAX_POWER_KEYS = listOf("максимальная мощность", "max power")
    val MIN_POWER_KEYS = listOf("минимальная мощность", "min power")
    val POWER_KEYS = listOf("мощность", "power")
    
    // Год
    val MIN_YEAR_KEYS = listOf("минимальный год", "min year")
    val MAX_YEAR_KEYS = listOf("максимальный год", "max year")
    val YEAR_KEYS = listOf("год", "year")
    
    // Ответы да/нет
    val YES_KEYS = listOf("да", "yes")
    val NO_KEYS = listOf("нет", "no")
}

