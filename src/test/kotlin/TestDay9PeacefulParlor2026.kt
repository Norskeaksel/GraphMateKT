import graphMateKT.solutions.adventOfCode.Day9PeacefulParlor2026
import graphMateKT.solutions.adventOfCode.Day9PeacefulParlor2026Part2


import org.assertj.core.api.Assertions.assertThat
import java.io.File
import org.junit.jupiter.api.Test

class Day9PeacefulParlor2026Test {

    @Test
    fun Day9PeacefulParlor2026a() {
        val expectedOutput = """290521"""
        File("src/test/SampleInput/Day9PeacefulParlor2026/input1").inputStream().use{
            assertThat(Day9PeacefulParlor2026(it)).isEqualTo(expectedOutput)
        }
    }

    @Test
    fun Day9PeacefulParlor2026b() {
        val expectedOutput = """50104"""
        File("src/test/SampleInput/Day9PeacefulParlor2026/input2").inputStream().use{
            assertThat(Day9PeacefulParlor2026(it)).isEqualTo(expectedOutput)
        }
    }

    @Test
    fun Day9PeacefulParlor2026c() {
        val expectedOutput = """1853455"""
        File("src/test/SampleInput/Day9PeacefulParlor2026/input3").inputStream().use{
            assertThat(Day9PeacefulParlor2026(it)).isEqualTo(expectedOutput)
        }
    }

    @Test
    fun Day9PeacefulParlor2026Part2a() {
        val expectedOutput = """662985"""
        File("src/test/SampleInput/Day9PeacefulParlor2026/input1").inputStream().use{
            assertThat(Day9PeacefulParlor2026Part2(it)).isEqualTo(expectedOutput)
        }
    }

    @Test
    fun Day9PeacefulParlor2026Part2c() {
        val expectedOutput = """2663193"""
        File("src/test/SampleInput/Day9PeacefulParlor2026/input3").inputStream().use{
            assertThat(Day9PeacefulParlor2026Part2(it)).isEqualTo(expectedOutput)
        }
    }
}