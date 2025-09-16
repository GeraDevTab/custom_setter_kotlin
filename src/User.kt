class User {
    var age: Int = 0
        set(value) {
            field = if (value >= 0) value else 0
        }
}

fun main() {
    val user = User()
    user.age = -5
    println("Age : ${user.age}")
}