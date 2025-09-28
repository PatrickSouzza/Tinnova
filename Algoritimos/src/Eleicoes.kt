class Eleicoes(
    private val total: Int,
    private val valid: Int,
    private val white: Int,
    private val blank: Int
){
    fun validPercent(): Double{
        return (valid.toDouble() / total) * 100
    }

    fun whitePercent(): Double{
        return  (white.toDouble() / total) * 100
    }

    fun blankPercent(): Double{
        return  (blank.toDouble() / total) * 100
    }

    fun print(): String{
        return """
            Total de Eleitores: $total
            Válidos: $valid (${String.format("%.2f", validPercent())}%)
            Brancos: $white (${String.format("%.2f", whitePercent())}%)
            Nulos: $blank (${String.format("%.2f", blankPercent())}%)
        """.trimIndent()
    }

}
fun main(){
    val eleicoes = Eleicoes(
        total = 1000,
        valid = 800,
        white = 150,
        blank = 50
    )
    println(eleicoes.print())
}