class Teacher(name: String,address: String) :Person(name,address) {
    var numCourses:Int=0
    var courses: MutableList<String> =mutableListOf()
    override fun toString(): String {
        return super.toString()
    }
    fun addCourse( course: String): Boolean {
        if (course in courses){
            return false
        }
        courses.add(course)
        numCourses++
        return true
    }
    fun removeCourse( course: String): Boolean {
        if (course in courses){
            courses.remove(course)
            numCourses--
            return true
        }

        return false
    }
}