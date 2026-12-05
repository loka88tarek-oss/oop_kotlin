import kotlin.math.sqrt

class Traingle (var side1: Double=1.0, var side2: Double=1.0, var side3: Double=1.0 ):GeometricObject() {

    fun getPerimeter(): Double{
        var perimeter:Double=side1+side2+side3
        return perimeter
    }
    fun getArea():Double{
        var halfPerimeter: Double=getPerimeter()/2
        var area: Double= sqrt(halfPerimeter*(halfPerimeter-side1)*(halfPerimeter-side2)*(halfPerimeter-side3))
   return area
    }

    override fun toString(): String {
        return "Triangle: side1 = $side1, side2 = $side2, side3 = $side3"


    }
}