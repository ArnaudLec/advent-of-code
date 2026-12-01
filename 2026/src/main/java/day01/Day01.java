package day01;

import utils.Utils;

import java.util.*;
import java.util.function.LongBinaryOperator;

class Day01 {

  public static long calc(String input, Comparator<Integer> sorter, int maxItems,
                          LongBinaryOperator longBinaryOperator) {
    List<Long> containerIds = Arrays.stream(Utils.splitLines(input)).map(Long::parseLong).toList();

    Map<Long, Integer> containerIdsOccurences = new HashMap<>();
    for (Long containerId : containerIds) {
      Integer occurences = containerIdsOccurences.computeIfAbsent(containerId, _ -> 0);
      occurences++;
      containerIdsOccurences.put(containerId, occurences);
    }

    return containerIdsOccurences.entrySet().stream()
            .sorted(Map.Entry.comparingByValue(sorter))
            .limit(maxItems)
            .peek(System.out::println)
            .mapToLong(Map.Entry::getKey)
            .reduce(longBinaryOperator)
            .orElse(0L);
  }
}
