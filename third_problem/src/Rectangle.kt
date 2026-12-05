

class Rectangle(var lenght:Int, var width:Int, color: String) :Shape(color){
    override fun getArea(): Double {
        return( lenght*width).toDouble()
    }

    override fun toString(): String {
        return "Area of rectangle is ${getArea()} lenght: $lenght width:$width"
    }
}