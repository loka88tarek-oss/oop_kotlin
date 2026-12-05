//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

    fun main() {
        val s :Student= Student("Malak", "Monufia")
        s.addCourseGrade("Math", 90)
        s.addCourseGrade("Java", 85)
        println(s)
        s.printGrades()
        println(s.getAverageGrades())

        val t:Teacher = Teacher("Ahmed", "Cairo")
        println(t.addCourse("Java"))

        println(t.removeCourse("C++"))
        println(t.removeCourse("Java"))
        println(t)
    }
