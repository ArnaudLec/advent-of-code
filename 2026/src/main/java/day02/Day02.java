package day02;

import java.util.Arrays;

class Day02
{
  private static final String WAYPOINTS = "roygbv";

  public static int part1(String program)
  {
    char currentWaypoint = 'r';
    int totalDistance = 0;
    for (int i = 0; i < program.length(); i++)
    {
      char nextWaypoint = program.charAt(i);
      int distanceBetweenWaypoints = distanceBetweenWaypoints(currentWaypoint, nextWaypoint);
      totalDistance += distanceBetweenWaypoints;
      currentWaypoint = nextWaypoint;
    }
    return totalDistance;
  }

  private static int distanceBetweenWaypoints(char currentWaypoint, char nextWaypoint)
  {
    if (nextWaypoint == currentWaypoint)
    {
      return WAYPOINTS.length();
    }
    int currentIndex = WAYPOINTS.indexOf(currentWaypoint);
    int nextIndex = WAYPOINTS.indexOf(nextWaypoint);
    if (currentIndex < nextIndex)
    {
      return nextIndex - currentIndex;
    }
    return WAYPOINTS.length() + nextIndex - currentIndex;
  }

  public static int part2(String program)
  {
    String rearangedProgram = rearrangeProgram(program);
    return part1(rearangedProgram);
  }

  private static String rearrangeProgram(String program)
  {
    char[] chars = program.toCharArray();
    Character[] boxed = new Character[chars.length];
    for (int i = 0; i < chars.length; i++)
    {
      boxed[i] = chars[i];
    }

    Arrays.sort(boxed, (a, b) -> {
      int distanceA = distanceBetweenWaypoints('r', a);
      int distanceB = distanceBetweenWaypoints('r', b);
      return Integer.compare(distanceB, distanceA);
    });

    for (int i = 0; i < chars.length; i++)
    {
      chars[i] = boxed[i];
    }

    return new String(chars);
  }
}
