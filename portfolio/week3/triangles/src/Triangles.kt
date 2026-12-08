// COMP2850 Portfolio: Week 2
// Functions for working with triangle geometry

import kotlin.math.sqrt

typealias Triangle = Triple<Double,Double,Double>

// Add isValidTriangle() and triangleArea() functions here

fun isValidTriangle(triangle: Triangle): Boolean {
    val(side1,side2,side3) = triangle
    if (side1 < side2 + side3  && side2 < side1 + side3 && side3 < side1 + side2) {
        return true
    }
    return false //each side shorten than other added up
}

fun triangleArea(triangle: Triangle): Double {
    val(side1,side2,side3) = triangle
    val final = (side1+side2+side3)/2 //sem-perimeter/heron
    return sqrt(final * (final - side1) * (final - side2) * (final - side3)) //area
}

