

class Rectangle (var width: Double=1.0, var height: Double=1.0,  color:String="white", filled: Boolean=false):GeometricObject() {
    fun getPerimeter(): Double{
        var perimeter:Double=(width+height)*2
        return perimeter
    }
    fun getArea():Double{

        var area: Double= width*height
        return area
    }

    override fun toString(): String {
        return "Rectangle: height = $height, width = $width"


    }
}