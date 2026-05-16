// ae_2026_Sebastian_Rojas_clase_4 main.kt
// Estructura del commit clase_4_3

data class Student(
    val id: Long,
    val name: String,
    val email: String,
    val grade: Int,
    val isActive: Boolean
)

fun getStudents(): List<Student>{
     val sebastian = Student(
        id = 1,
        name = "Sebastian",
        email = "sebastian@puce.com",
        grade = 8,
        isActive = true
        )
      val josue = Student(
        id = 2,
        name = "Josue",
        email = "josue@puce.com",
        grade = 7,
        isActive = true
        )
       val diego = Student(
        id = 3,
        name = "Diego",
        email = "diego@puce.com",
        grade = 6,
        isActive = true
        )
       return listOf(sebastian, josue, diego)
}

// ↓ Es la firma de mi funcion (funtionSignature)
fun getResult(grade: Int): String {
    return if (grade > 7) {
        "Aprobado"
    } else {
        "Reprobado"
    }
    // return if (grade > 7) "Aprobado" else "Reprobado"
}

fun main() {
    // Usamos filter para filtrar los estudiantes
    val approvedStudents = getStudents()
        .filter { it.grade >= 7 }
        .sortedBy { it.name }

    for (student in approvedStudents) {
        println("${student.name} esta ${getResult(student.grade)}")
    }
}






