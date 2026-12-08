import graphMateKT.solutions.adventOfCode.Day5RhythmicFactory2026
        

import org.assertj.core.api.Assertions.assertThat
import java.io.File
import org.junit.jupiter.api.Test

class Day5RhythmicFactory2026Test {

    @Test
    fun Day5RhythmicFactory2026a() {
        val expectedOutput = """4268"""
        File("src/test/SampleInput/Day5RhythmicFactory2026/input1").inputStream().use{
            assertThat(Day5RhythmicFactory2026(it)).isEqualTo(expectedOutput)
        }
    }
    @Test
    fun Day5RhythmicFactory2026b() {
        val expectedOutput = """25836"""
        File("src/test/SampleInput/Day5RhythmicFactory2026/input2").inputStream().use{
            assertThat(Day5RhythmicFactory2026(it)).isEqualTo(expectedOutput)
        }
    }
    @Test
    fun Day5RhythmicFactory2026c() {
        val expectedOutput = """35332647"""
        File("src/test/SampleInput/Day5RhythmicFactory2026/input1").inputStream().use{
            assertThat(Day5RhythmicFactory2026(it, Double.POSITIVE_INFINITY)).isEqualTo(expectedOutput)
        }
    }
    @Test
    fun Day5RhythmicFactory2026d() {
        val expectedOutput = """38417765"""
        File("src/test/SampleInput/Day5RhythmicFactory2026/input2").inputStream().use{
            assertThat(Day5RhythmicFactory2026(it, Double.POSITIVE_INFINITY)).isEqualTo(expectedOutput)
        }
    }
}