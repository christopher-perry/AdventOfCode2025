package dayOne

import kotlin.math.abs
import kotlin.math.sign

class PartTwo : DayOne() {
    override fun countZeros(): Int {
        fun wrapAround(pos: Int) = when (pos) {
            100 -> 0
            -1 -> 99
            else -> pos
        }

        instructions.forEach { totalMove ->
            val stepAmount = totalMove.sign
            val amount = abs(totalMove)
            // Brute force it because edge cases are too complicated for fancy maths
            (0.until(amount)).forEach { _ ->
                currentPosition = wrapAround(currentPosition + stepAmount)

                if (currentPosition == 0) {
                    zeroCount++
                }
            }
        }

        return zeroCount
    }
}

fun main() {
    println(PartTwo().countZeros())
}