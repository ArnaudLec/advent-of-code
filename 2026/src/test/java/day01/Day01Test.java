package day01;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import utils.TestUtils;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;

import static org.junit.jupiter.api.Assertions.assertEquals;

class Day01Test {
  private static final Path INPUT_FILE_PATH = TestUtils.getInputFile("day01-input.txt");

  private static final String EXAMPLE = """
          57
          57
          55
          57
          76
          78
          57
          45
          43
          78
          43
          76
          43
          78
          57
          45
          57
          76
          43
          43
          76
          """;

  @Nested
  class Part1 {

    @Test
    void example() {
      assertEquals(186276, Day01.calc(EXAMPLE, (a, b) -> b - a, 3, Math::multiplyExact));
    }

    @Test
    void inputFile() throws Exception {
      String file = Files.readString(INPUT_FILE_PATH);

      System.out.println(Day01.calc(file, (a, b) -> b - a, 3, Math::multiplyExact));
    }
  }

  @Nested
  class Part2 {

    @Test
    void example() {
      assertEquals(193050, Day01.calc(EXAMPLE, Comparator.comparingInt(i -> i), 3, Math::multiplyExact));
    }

    @Test
    void inputFile() throws Exception {
      String file = Files.readString(INPUT_FILE_PATH);

      System.out.println(Day01.calc(file, Comparator.comparingInt(i -> i), 3, Math::multiplyExact));
    }
  }

}
