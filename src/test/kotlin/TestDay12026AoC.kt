import graphMateKT.solutions.Day12026AoC
        

import org.assertj.core.api.Assertions.assertThat
import java.io.File
import org.junit.jupiter.api.Test
import graphMateKT.solutions.Day12026AoCPart2

class Day12026AoCTest {

    @Test
    fun Day12026AoCa() {
        val expectedOutput = 186276
        File("src/test/SampleInput/Day12026AoC/input1").inputStream().use{
            assertThat(Day12026AoC(it)).isEqualTo(expectedOutput)
        }
    }

    @Test
    fun Day12026AoCb() {
        val expectedOutput = 45 * 78 * 55
        File("src/test/SampleInput/Day12026AoC/input1").inputStream().use{
            assertThat(Day12026AoCPart2(it)).isEqualTo(expectedOutput)
        }
    }
}