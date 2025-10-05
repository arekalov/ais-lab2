package com.arekalov
import org.semanticweb.owlapi.apibinding.OWLManager
import org.semanticweb.owlapi.model.*
import java.io.File

/**
 * Сервис для работы с онтологией автомобилей ВАЗ
 */
class OntologyService(ontologyFile: File) {
    private val manager = OWLManager.createOWLOntologyManager()
    private val ontology = manager.loadOntologyFromOntologyDocument(ontologyFile)
    private val ns = Constants.ONTOLOGY_NAMESPACE
    
    /**
     * Получить всех индивидов класса VazCar
     */
    private fun getAllVazCars(): List<OWLNamedIndividual> {
        val vazCarIri = IRI.create("$ns${Constants.VAZ_CAR_CLASS}")
        return ontology.individualsInSignature.toList().filter { individual ->
            ontology.classAssertionAxioms(individual).toList().any { ax ->
                ax.classesInSignature.toList().any { it.iri == vazCarIri }
            }
        }
    }
    
    /**
     * Извлечь информацию об автомобиле из онтологии
     */
    private fun extractCarInfo(car: OWLNamedIndividual): CarInfo {
        val name = car.iri.shortForm
        
        val bodyType = getObjectPropertyValue(car, Constants.BODY_TYPE_PROPERTY)
        val status = getObjectPropertyValue(car, Constants.PRODUCTION_STATUS_PROPERTY)
        val price = getDataPropertyValue(car, Constants.PRICE_PROPERTY)
        val power = getDataPropertyValue(car, Constants.POWER_PROPERTY)
        val startYear = getDataPropertyValue(car, Constants.START_YEAR_PROPERTY)
        val endYear = getDataPropertyValue(car, Constants.END_YEAR_PROPERTY)
        
        return CarInfo(name, bodyType, status, price, power, startYear, endYear)
    }
    
    /**
     * Получить значение Object Property
     */
    private fun getObjectPropertyValue(individual: OWLNamedIndividual, propertyName: String): String? {
        return ontology.objectPropertyAssertionAxioms(individual).toList().firstOrNull {
            it.property.asOWLObjectProperty().iri == IRI.create("$ns$propertyName")
        }?.`object`?.asOWLNamedIndividual()?.iri?.shortForm
    }
    
    /**
     * Получить значение Data Property
     */
    private fun getDataPropertyValue(individual: OWLNamedIndividual, propertyName: String): Double? {
        return ontology.dataPropertyAssertionAxioms(individual).toList().firstOrNull {
            it.property.asOWLDataProperty().iri == IRI.create("$ns$propertyName")
        }?.`object`?.literal?.toDoubleOrNull()
    }
    
    /**
     * Проверить наличие Object Property со значением
     */
    private fun hasObjectPropertyValue(
        individual: OWLNamedIndividual,
        propertyName: String,
        expectedValue: String
    ): Boolean {
        val needed = IRI.create("$ns$expectedValue")
        return ontology.objectPropertyAssertionAxioms(individual).toList().any { ax ->
            ax.property.asOWLObjectProperty().iri == IRI.create("$ns$propertyName") &&
                    ax.`object`.asOWLNamedIndividual().iri == needed
        }
    }
    
    /**
     * Получить все значения Data Property
     */
    private fun getDataPropertyValues(individual: OWLNamedIndividual, propertyName: String): List<Double> {
        return ontology.dataPropertyAssertionAxioms(individual).toList()
            .filter { it.property.asOWLDataProperty().iri == IRI.create("$ns$propertyName") }
            .mapNotNull { it.`object`.literal.toDoubleOrNull() }
    }
    
    /**
     * Фильтровать автомобили по предпочтениям пользователя
     */
    fun findCars(preferences: UserPreferences): List<CarInfo> {
        return getAllVazCars().filter { car ->
            matchesPreferences(car, preferences)
        }.map { extractCarInfo(it) }
    }
    
    /**
     * Проверить соответствие автомобиля предпочтениям
     */
    private fun matchesPreferences(car: OWLNamedIndividual, preferences: UserPreferences): Boolean {
        // Фильтрация по типу кузова
        if (preferences.bodyType != null) {
            if (!hasObjectPropertyValue(car, Constants.BODY_TYPE_PROPERTY, preferences.bodyType!!)) {
                return false
            }
        }
        
        // Фильтрация по статусу производства
        if (preferences.productionStatus != null) {
            if (!hasObjectPropertyValue(car, Constants.PRODUCTION_STATUS_PROPERTY, preferences.productionStatus!!)) {
                return false
            }
        }
        
        // Фильтрация по цене
        if (preferences.minPrice != null || preferences.maxPrice != null) {
            val prices = getDataPropertyValues(car, Constants.PRICE_PROPERTY)
            if (prices.isEmpty()) return false
            if (preferences.minPrice != null && prices.all { it < preferences.minPrice!! }) return false
            if (preferences.maxPrice != null && prices.all { it > preferences.maxPrice!! }) return false
        }
        
        // Фильтрация по мощности
        if (preferences.minPower != null || preferences.maxPower != null) {
            val powers = getDataPropertyValues(car, Constants.POWER_PROPERTY)
            if (powers.isEmpty()) return false
            if (preferences.minPower != null && powers.all { it < preferences.minPower!! }) return false
            if (preferences.maxPower != null && powers.all { it > preferences.maxPower!! }) return false
        }
        
        // Фильтрация по году начала производства
        if (preferences.minYear != null || preferences.maxYear != null) {
            val startYears = getDataPropertyValues(car, Constants.START_YEAR_PROPERTY)
            if (startYears.isEmpty()) return false
            if (preferences.minYear != null && startYears.all { it < preferences.minYear!! }) return false
            if (preferences.maxYear != null && startYears.all { it > preferences.maxYear!! }) return false
        }
        
        return true
    }
    
    /**
     * Получить статистику по всем автомобилям
     */
    fun getStatistics(): Map<String, Any> {
        val allCars = getAllVazCars().map { extractCarInfo(it) }
        
        return mapOf(
            "total" to allCars.size,
            "currentlyProduced" to allCars.count { it.productionStatus == Constants.CURRENTLY_PRODUCED },
            "removed" to allCars.count { it.productionStatus == Constants.REMOVED_FROM_PRODUCTION },
            "avgPrice" to (allCars.mapNotNull { it.price }.average().takeIf { !it.isNaN() } ?: 0.0),
            "avgPower" to (allCars.mapNotNull { it.power }.average().takeIf { !it.isNaN() } ?: 0.0)
        )
    }
}

