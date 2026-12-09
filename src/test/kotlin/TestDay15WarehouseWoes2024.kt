import graphMateKT.solutions.adventOfCode.Day15WarehouseWoes2024Part1
import graphMateKT.solutions.adventOfCode.Day15WarehouseWoes2024Part2


import org.assertj.core.api.Assertions.assertThat
import java.io.File
import org.junit.jupiter.api.Test

class Day15WarehouseWoes2024Test {

    @Test
    fun Day15WarehouseWoes2024a() {
        val expectedOutput = 2028
        File("src/test/SampleInput/Day15WarehouseWoes2024/input1").inputStream().use {
            assertThat(Day15WarehouseWoes2024Part1(it)).isEqualTo(expectedOutput)
        }
    }

    @Test
    fun Day15WarehouseWoes2024b() {
        val expectedOutput = 10092
        File("src/test/SampleInput/Day15WarehouseWoes2024/input2").inputStream().use {
            assertThat(Day15WarehouseWoes2024Part1(it)).isEqualTo(expectedOutput)
        }
    }

    /*@Test
    fun Day15WarehouseWoes2024a2() {
        val expectedOutput = 9021
        File("src/test/SampleInput/Day15WarehouseWoes2024/input3").inputStream().use {
            assertThat(Day15WarehouseWoes2024Part2(it)).isEqualTo(expectedOutput)
        }
    }


    @Test
    fun Day15WarehouseWoes2024b2() {
        val expectedOutput = 9021
        File("src/test/SampleInput/Day15WarehouseWoes2024/input2").inputStream().use {
            assertThat(Day15WarehouseWoes2024Part2(it)).isEqualTo(expectedOutput)
        }
    }*/
}