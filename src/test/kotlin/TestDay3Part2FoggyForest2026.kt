import graphMateKT.solutions.adventOfCode.Day3Part2FoggyForest2026
        

import org.assertj.core.api.Assertions.assertThat
import java.io.File
import org.junit.jupiter.api.Test

class Day3Part2FoggyForest2026Test {

    @Test
    fun Day3Part2FoggyForest2026a() {
        val expectedOutput = """6"""
        File("src/test/SampleInput/Day3Part2FoggyForest2026/input1").inputStream().use{
            assertThat(Day3Part2FoggyForest2026(it)).isEqualTo(expectedOutput)
        }
    }

    @Test
    fun Day3Part2FoggyForest2026b() {
        val expectedOutput = """6"""
        File("src/test/SampleInput/Day3Part2FoggyForest2026/input2").inputStream().use{
            assertThat(Day3Part2FoggyForest2026(it)).isEqualTo(expectedOutput)
        }
    }

    @Test
    fun Day3Part2FoggyForest2026c() {
        val expectedOutput = """5"""
        File("src/test/SampleInput/Day3Part2FoggyForest2026/input3").inputStream().use{
            assertThat(Day3Part2FoggyForest2026(it)).isEqualTo(expectedOutput)
        }
    }

    @Test
    fun Day3Part2FoggyForest2026d() {
        val expectedOutput = """196"""
        File("src/test/SampleInput/Day3Part2FoggyForest2026/input4").inputStream().use{
            assertThat(Day3Part2FoggyForest2026(it)).isEqualTo(expectedOutput)
        }
    }

    @Test
    fun Day3Part2FoggyForest2026e() {
        val expectedOutput = """1"""
        File("src/test/SampleInput/Day3Part2FoggyForest2026/input5").inputStream().use{
            assertThat(Day3Part2FoggyForest2026(it)).isEqualTo(expectedOutput)
        }
    }
}