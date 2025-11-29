fun main() {
    val number = readLine()!!.toInt()
    val hours = readLine()!!.toInt()
    val valuePerHour = readLine()!!.toDouble()

    val salary = hours * valuePerHour

    println("NUMBER = $number")
    println("SALARY = U$ %.2f".format(salary))
}
