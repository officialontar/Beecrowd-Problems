fun main() {
    val A = readLine()!!.toDouble()
    val B = readLine()!!.toDouble()

    val MEDIA = (A * 3.5 + B * 7.5) / 11.0

    println("MEDIA = %.5f".format(MEDIA))
}
