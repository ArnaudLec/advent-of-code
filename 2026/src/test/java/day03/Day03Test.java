package day03;

import static org.junit.jupiter.api.Assertions.*;

import java.nio.file.Files;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import utils.TestUtils;

class Day03Test
{
  private static final String INPUT;

  static
  {
    try
    {
      INPUT = Files.readString(TestUtils.getInputFile("day03-input.txt"))
        .trim();
    }
    catch (Exception e)
    {
      throw new RuntimeException(e);
    }
  }

  @Nested
  class Part1
  {

    @ParameterizedTest
    @ValueSource(strings = { """
        #...#
        .....
        .....
        .....
        #...#
        """, """
        .#..#
        .....
        .....
        .#..#
        .....
        """, """
        .....
        .....
        .##..
        .##..
        .....
        """, """
        #.###
        .##.#
        ##.##
        .#.#.
        .##.#
        """ })
    void example1Square(String map)
    {
      assertEquals(1, Day03.part1(map));
    }

    @ParameterizedTest
    @ValueSource(strings = { """
        #..#
        .##.
        .##.
        #..#""", """
        #...#
        .....
        ..#.#
        .....
        #.#.#""", """
        #...#..
        .......
        ..#...#
        .......
        #...#..
        .......
        ..#...#""", """
        .##..
        .##.#
        .....
        #.##.
        ..##.
        """ })
    void example2Squares(String map)
    {
      assertEquals(2, Day03.part1(map));
    }

    @Test
    void example5Squares()
    {
      assertEquals(5, Day03.part1("""
          #.#.#
          .....
          #.#.#
          .....
          #.#.#"""));
    }

    @Test
    void example30Squares()
    {
      assertEquals(30, Day03.part1("""
          #####
          #####
          #####
          #####
          #####"""));
    }

    @Test
    void inputFile()
    {
      System.out.println(assertDoesNotThrow(() -> Day03.part1(INPUT)));
    }
  }

  @Nested
  class Part2
  {

    @Test
    void example()
    {
      assertEquals(0, Day03.part2(""));
    }

    @Test
    void inputFile()
    {
      System.out.println(assertDoesNotThrow(() -> Day03.part2(INPUT)));
    }
  }

}
