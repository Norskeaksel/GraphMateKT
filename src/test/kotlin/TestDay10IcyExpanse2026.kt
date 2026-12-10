import graphMateKT.solutions.adventOfCode.Day10IcyExpanse2026
import graphMateKT.solutions.adventOfCode.Day10IcyExpanse2026Part2


import org.assertj.core.api.Assertions.assertThat
import java.io.File
import org.junit.jupiter.api.Test

class Day10IcyExpanse2026Test {

    @Test
    fun Day10IcyExpanse2026a() {
        val expectedOutput = 48384L
        File("src/test/SampleInput/Day10IcyExpanse2026/input1").inputStream().use {
            assertThat(Day10IcyExpanse2026(it)).isEqualTo(expectedOutput)
        }
    }

    @Test
    fun Day10IcyExpanse2026Part2a() {
        val expectedOutput = 11424L
        File("src/test/SampleInput/Day10IcyExpanse2026/input1").inputStream().use {
            assertThat(Day10IcyExpanse2026Part2(it)).isEqualTo(expectedOutput)
        }
    }

    /*@Test
    fun Day10IcyExpanse2026Part2b() {
        val expectedOutput = -1L
        File("src/test/SampleInput/Day10IcyExpanse2026/input2").inputStream().use {
            assertThat(Day10IcyExpanse2026Part2(it)).isEqualTo(expectedOutput)
        }
    }*/
}