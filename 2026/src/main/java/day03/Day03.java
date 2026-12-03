package day03;

import utils.Utils;

class Day03
{

  static int part1(String map)
  {
    int result = 0;
    char[][] mapArrs = Utils.to2dArray(map);
    for (int line = 0; line < mapArrs.length; line++)
    {
      for (int col = 0; col < mapArrs[line].length; col++)
      {
        if (mapArrs[line][col] == '#')
        {
          for (int col2 = col + 1; col2 < mapArrs[line].length; col2++)
          {
            if (mapArrs[line][col2] == '#')
            {
              int distance = col2 - col;
              int squareLine = line + distance;
              if (squareLine < mapArrs.length && mapArrs[squareLine][col] == '#' &&
                mapArrs[squareLine][col2] == '#')
              {
                result++;
              }
            }
          }
        }
      }
    }
    return result;
  }

  static int part2(String map)
  {
    return 0;
  }
}
