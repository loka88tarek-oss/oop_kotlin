

class Triangle(var base:Int, var height:Int, color: String) :Shape(color){
    override fun getArea(): Double {
        return (.5*base*height)
    }

    override fun toString(): String {

        return "Area of triangle is ${getArea()} base: $base height:$height"
    }
}