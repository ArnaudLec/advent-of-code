package day02;

import static org.junit.jupiter.api.Assertions.*;

import java.nio.file.Files;
import java.nio.file.Path;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import utils.TestUtils;

class Day02Test
{
  private static final Path INPUT_FILE_PATH = TestUtils.getInputFile("day02-input.txt");

  @Nested
  class Part1
  {

    @ParameterizedTest
    @CsvSource("""
        11, roygbv
        30, vbgyor
        35, vvvvvv
        """)
    void example(int expected, String program)
    {
      assertEquals(expected, Day02.part1(program));
    }

    @Test
    void inputFile() throws Exception
    {
      String file = Files.readString(INPUT_FILE_PATH).trim();
      System.out.println(Day02.part1(file));
    }
  }

  @Nested
  class Part2
  {
    @ParameterizedTest
    @CsvSource("""
        32, rybryb
        33, vrvbvg
        55, groovyyoyo
        103, roygbvroygbvroygbv
        """)
    void example(int expected, String program)
    {
      assertEquals(expected, Day02.part2(program));
    }

    @Test
    void inputFile() throws Exception
    {
      String file = Files.readString(INPUT_FILE_PATH).trim();
      System.out.println(Day02.part2(file));
    }
  }

}
