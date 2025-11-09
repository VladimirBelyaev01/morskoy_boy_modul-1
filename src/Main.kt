//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    println("МОРСКОЙ БОЙ")

    val compPole = Array(6) { Array(6) { '~' } }

    val igrokPole = Array(6) { Array(6) { '~' } }

    compPole[1][2] = 'K'
    compPole[3][4] = 'K'
    compPole[5][1] = 'K'
    compPole[2][5] = 'K'
    compPole[4][3] = 'K'

    var ostKorab = 5
    var vsegoVystrelov = 0

    println("У компьютера 5 кораблей!")
    println("Твое поле:")

    while (ostKorab > 0) {
        pokazatPole(igrokPole)

        println("Куда стреляем?( пиши по типу 1 2 )")
        val vvod = readLine()

        if (vvod == null || vvod.length < 3) {
            println("Вводи 2 цифры через пробел")
            continue
        }

        val chasti = vvod.split(" ")
        if (chasti.size != 2) {
            println("Введи ДВЕ цифры через пробел!")
            continue
        }

        val x = chasti[0].toIntOrNull()
        val y = chasti[1].toIntOrNull()

        if (x == null || y == null) {
            println("Это не цифры!")
            continue
        }

        if (x < 1 || x > 6 || y < 1 || y > 6) {
            println("Цифры должны быть от 1 до 6!")
            continue
        }

        val indexX = x - 1
        val indexY = y - 1

        vsegoVystrelov++

        if (compPole[indexX][indexY] == 'K') {
            println("ЕСТЬ ПРОБИТИЕ!")
            igrokPole[indexX][indexY] = 'X'
            compPole[indexX][indexY] = 'X'
            ostKorab--
            println("Осталось кораблей: $ostKorab")
        } else {
            println("НЕ ПОПАЛ")
            igrokPole[indexX][indexY] = 'O'
        }

    }

    pokazatPole(igrokPole)
    println("ПОЗДРАВЛЯЮ ПОБЕДИЛ")
    println("Ты потопил все корабли за $vsegoVystrelov выстрелов")
}

fun pokazatPole(pole: Array<Array<Char>>) {
    println("  1 2 3 4 5 6")
    for (i in 0..5) {
        print("${i + 1} ")
        for (j in 0..5) {
            print("${pole[i][j]} ")
        }
        println()
    }
}