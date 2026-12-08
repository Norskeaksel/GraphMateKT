import graphMateKT.solutions.adventOfCode.Day6ObscuredAirfield2026
        

import org.assertj.core.api.Assertions.assertThat
import java.io.File
import org.junit.jupiter.api.Test

class Day5ObscuredAirfield2026Test {

    @Test
    fun Day6ObscuredAirfield2026a() {
        val expectedOutput = """6"""
        File("src/test/SampleInput/Day6ObscuredAirfield2026/input1").inputStream().use{
            assertThat(Day6ObscuredAirfield2026(it)).isEqualTo(expectedOutput)
        }
    }
}