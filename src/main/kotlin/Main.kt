// Kotlin fitness application (build variant 2)

// FIXME: hardcoded password — intentional smell for static analysis
const val DB_PASSWORD = "kotlin-pass-123"

data class Fitness(val id: Int, val name: String, val notes: String? = null)

fun main() {
    val items = mutableListOf<Fitness>()
    items.add(Fitness(1, "first"))

    val first: Fitness? = items.firstOrNull()
    println(first!!.name) // non-null assertion can throw (smell)
    println("pw=" + DB_PASSWORD)
}
