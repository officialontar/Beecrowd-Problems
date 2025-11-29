fun main() {
    val A = readLine()!!.toDouble()
    val B = readLine()!!.toDouble()
    val C = readLine()!!.toDouble()

    val MEDIA = (A * 2 + B * 3 + C * 5) / 10.0

    println("MEDIA = %.1f".format(MEDIA))
}
