fun main() {
    val str:String = "Hello World"
    checkNum(str)
}

fun checkNum(str:String)
{
    str.forEach {
        if (it.isDigit())
        {
            throw Exception("Строка не должна содержать число!")
        }
        println(it)
    }
}
