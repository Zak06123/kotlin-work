// COMP2850 Portfolio: Week 3
// Tests for median()

import io.kotest.core.spec.style.FreeSpec
import io.kotest.assertions.throwables.shouldThrow
import io.kotest.matchers.shouldBe
import io.kotest.matchers.doubles.plusOrMinus

const val tolerance = 0.000001

@Suppress("Unused")
class MedianTest : FreeSpec({
    "Exception when size=0" {
        shouldThrow<IllegalArgumentException> {
            median(listOf())
        }
    }

    "Median when size=1" {
        median(listOf(5.6)) shouldBe (5.6 plusOrMinus tolerance)
    }

    "Median when size=2" {
        median(listOf(5.6, -1.2)) shouldBe (2.2 plusOrMinus tolerance)
    }

    "Median when size=3" {
        median(listOf(5.6, -1.2, 7.0)) shouldBe (5.6 plusOrMinus tolerance)
    }

    "Median when size=4" {
        median(listOf(5.6, -1.2, 7.0, -0.3)) shouldBe (2.65 plusOrMinus tolerance)
    }
})