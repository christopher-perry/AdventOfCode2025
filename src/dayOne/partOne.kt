package dayOne

import parser.InputParser

open class DayOne() {
    var zeroCount = 0
    val instructions = InputParser.parseInput("dayOne.txt")
        .map { line ->
            val direction = if (line[0] == 'L') 1 else -1
            line.drop(1).toInt() * direction
        }
    var currentPosition = 50

    open fun countZeros(): Int {
        instructions.forEach { move ->
            println("Current position: $currentPosition, moving $move")
            currentPosition += move
            // handle the passing 99/0, starting over cases
            while (currentPosition !in 0..99) {
                if (currentPosition > 99) {
                    currentPosition -= 100
                }
                if (currentPosition < 0) {
                    currentPosition += 100
                }
                println(currentPosition)
            }
            if (currentPosition == 0) {
                zeroCount++
            }
        }
        return zeroCount
    }
}

fun main() {
    println(DayOne().countZeros())
}