import graphMateKT.solutions.adventOfCode.Day2FulminatingFarmland2026
        

import org.assertj.core.api.Assertions.assertThat
import java.io.File
import org.junit.jupiter.api.Test

class Day2FulminatingFarmland2026Test {

    @Test
    fun Day2FulminatingFarmland2026a() {
        val expectedOutput = """11"""
        File("src/test/SampleInput/Day2FulminatingFarmland2026/input1").inputStream().use{
            assertThat(Day2FulminatingFarmland2026(it)).isEqualTo(expectedOutput)
        }
    }

    @Test
    fun Day2FulminatingFarmland2026b() {
        val expectedOutput = """30"""
        File("src/test/SampleInput/Day2FulminatingFarmland2026/input2").inputStream().use{
            assertThat(Day2FulminatingFarmland2026(it)).isEqualTo(expectedOutput)
        }
    }

    @Test
    fun Day2FulminatingFarmland2026c() {
        val expectedOutput = """35"""
        File("src/test/SampleInput/Day2FulminatingFarmland2026/input3").inputStream().use{
            assertThat(Day2FulminatingFarmland2026(it)).isEqualTo(expectedOutput)
        }
    }
}