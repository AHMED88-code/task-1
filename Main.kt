fun main(){
    val score = 95
    when (score) {
        in 90..100 ->println("A Excellent")
        in 80..89 ->println("B Good")
        in 70..79 ->println("C Averge")
        else -> println("F")
    }
}