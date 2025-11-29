fun main() {
    val name = readLine()!!
    val fixedSalary = readLine()!!.toDouble()
    val totalSales = readLine()!!.toDouble()

    val totalSalary = fixedSalary + totalSales * 0.15

    println("TOTAL = $ %.2f".format(totalSalary))
}
