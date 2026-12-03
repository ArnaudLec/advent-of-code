package day02;

class Day02
{

  private static final String WAYPOINTS = "roygbv";

  public static int part1(String program)
  {
    char[] programChars = program.toCharArray();
    char currentWaypoint = 'r';
    int totalDistance = 0;
    for (int i = 0; i < programChars.length; i++)
    {
      char nextWaypoint = programChars[i];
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
}
