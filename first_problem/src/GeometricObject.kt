open class GeometricObject(var color: String="white", var filled: Boolean=false) {
    override fun toString(): String{
        return " color $color filled $filled"
    }
}