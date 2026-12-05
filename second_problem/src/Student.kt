class Student (name: String,address: String,)
    :Person(name,address) {
    var numOfCourse:Int=0
    var courses: MutableList<String> =mutableListOf()
    var grades: MutableList<Int> =mutableListOf()
    override fun toString(): String {
        return "Student ${ super.toString() }"
    }
    fun addCourseGrade(course: String,grade:Int): Unit{
        if (course !in courses){
            courses.add(course)
            numOfCourse++
            grades.add(grade)
        }
    }
    fun printGrades():Unit{
       for (i in courses.indices){
           println("Course ${courses[i]} Grade ${grades[i]}")
       }


    }
    fun getAverageGrades():Double{
        var sum :Double=0.0
        for (grade in grades){
             sum+=grade
        }
           var average: Double=  sum/grades.size
        return average
    }
}