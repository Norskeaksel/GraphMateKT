import graphMateKT.solutions.adventOfCode.Day3FoggyForest2026
        

import org.assertj.core.api.Assertions.assertThat
import java.io.File
import org.junit.jupiter.api.Test

class Day3FoggyForest2026Test {

    @Test
    fun Day3FoggyForest2026a() {
        val expectedOutput = """1"""
        File("src/test/SampleInput/Day3FoggyForest2026/input1").inputStream().use{
            assertThat(Day3FoggyForest2026(it)).isEqualTo(expectedOutput)
        }
    }

    @Test
    fun Day3FoggyForest2026b() {
        val expectedOutput = """2"""
        File("src/test/SampleInput/Day3FoggyForest2026/input2").inputStream().use{
            assertThat(Day3FoggyForest2026(it)).isEqualTo(expectedOutput)
        }
    }

    @Test
    fun Day3FoggyForest2026c() {
        val expectedOutput = """5"""
        File("src/test/SampleInput/Day3FoggyForest2026/input3").inputStream().use{
            assertThat(Day3FoggyForest2026(it)).isEqualTo(expectedOutput)
        }
    }

    @Test
    fun Day3FoggyForest2026d() {
        val expectedOutput = """30"""
        File("src/test/SampleInput/Day3FoggyForest2026/input4").inputStream().use{
            assertThat(Day3FoggyForest2026(it)).isEqualTo(expectedOutput)
        }
    }
}