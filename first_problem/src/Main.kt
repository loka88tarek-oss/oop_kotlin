//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
var x:Traingle=Traingle(2.0,3.0,4.0)
    println("${x.toString()}\n traingle perimeter is ${x.getPerimeter()}\n traingle area is ${x.getArea()}")
    var y:Rectangle=Rectangle(2.0,3.0)
    println(" ${y.toString()}\n rectangle perimeter is ${y.getPerimeter()}\n rectangle area is ${y.getArea()}")
}