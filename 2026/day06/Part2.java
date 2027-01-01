import java.io.File;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collector;
import java.util.stream.Collectors;

record Pair(int x, int y) {

}

void generateMap(Set<Integer> corners, Map<Integer, Set<Integer>> nodes, int side, int middleId) {

  int cornerIdStart = corners.stream().sorted().toList().getFirst();

  IO.println("cornerIdStart: " + cornerIdStart);

  List<List<Integer>> map = new ArrayList<>();

  for (int i = 0; i < side; i++) {
    List<Integer> newOne = new ArrayList<>();
    for (int j = 0; j < side; j++) {
      newOne.add(0);
    }
    map.add(newOne);
  }

  map.get(0).set(0, cornerIdStart);

  // Set<Integer> yeesh = nodes.get(cornerIdStart);

  List<Pair> indices = new ArrayList<>();

  boolean dirXright = true;
  boolean dirYdown = true;

  boolean dirX = true;

  int countXmax = side ;
  int countYmax = side - 1;

  int countX = countXmax;
  int countY = countYmax;

  int x = -1;
  int y = 0;
  for (int i = 0; i < side * side; i++) {
    if (dirX && dirXright) {
      x++;
    } else if (dirX && !dirXright) {
      x--;
    } else if (!dirX && dirYdown) {
      y++;
    } else if (!dirX && !dirYdown) {
      y--;
    } else {
      throw new RuntimeException("AAH" + dirXright + " - " + dirX + " - " + dirYdown);
    }

    indices.add(new Pair(x, y));

    if (dirX) {
      countX--;
    } else {
      countY--;
    }

    if (countX == 0) {
      if(dirXright){
        countXmax--;
      }
      dirXright = !dirXright;
      dirX = false;

      countX = countXmax;
    } else if (countY == 0) {
      if(dirYdown){
        countYmax--;
      }
      dirYdown = !dirYdown;
      dirX = true;

      countY = countYmax;
    }
  }

  IO.println(indices);

  int newCornerId = cornerIdStart;
  Set<Integer> toBeIgnored = new HashSet<>();
  map.get(0).set(0, newCornerId);
  toBeIgnored.add(newCornerId);
  int nextVal = nodes.get(newCornerId).stream().iterator().next();

  map.get(0).set(1, nextVal);
  toBeIgnored.add(nextVal);

  for (Pair pair : indices) {
    if (pair.y == 0 && pair.x < 2) {
      continue;
    }
    final int nextValTmp = nextVal;
    List<Integer> potentialValues = nodes.get(nextVal).stream().filter(a -> !toBeIgnored.contains(a))
        .filter(a -> a != nextValTmp).toList();

    nextVal = -1;
    if (potentialValues.size() == 1) {
      nextVal = potentialValues.getFirst();
    } else if (potentialValues.size() == 2) {
      for (int potVal : potentialValues) {
        int count = (int)nodes.get(potVal).stream().filter(a-> !toBeIgnored.contains(a)).count();
        if (count <= 2){
          nextVal = potVal;
          break;
        }
      }
    } else {
      throw new RuntimeException("AAAAAAAH");
    }
    if(nextVal == -1){
      throw new RuntimeException("-1 AAHNOO");
    }

    IO.println("newVal: " + nextVal + " - " + pair);
    map.get(pair.y).set(pair.x, nextVal);

    toBeIgnored.add(nextVal);
  }

  int yprint = 0;
  for (List<Integer> ints : map) {
    int xprint = 0;
    for (Integer int1 : ints) {
      IO.print("y:"+yprint + " x:" + xprint);
      IO.print(" - val:" + int1);
      IO.print("\t");

      xprint++;
    }
    yprint++;
    IO.println();
    IO.println();
  }

}

private List<Integer> genTopRow(int newCornderId, Map<Integer, Set<Integer>> nodes, Set<Integer> toBeIgnored,
    List<Integer> prevRow, int side) {
  List<Integer> newTopRow = new ArrayList<>();

  newTopRow.add(newCornderId);
  int prevValue = newCornderId;
  int count = 1;
  while (newTopRow.size() < side) {
    Set<Integer> newVals = nodes.get(prevValue).stream().filter(a -> !newTopRow.contains(a))
        .filter(a -> !prevRow.contains(a)).collect(Collectors.toSet());
    IO.println("count: " + count + "/" + side);
    IO.println("Potential new vals: " + newVals);

    for (int i : newVals) {
      IO.println("pot val: " + i);
      IO.println("unfiltered: " + nodes.get(i));
      IO.println("in prevRow: " + nodes.get(i).stream().filter(a -> prevRow.contains(a)).toList());
      IO.println("in this row already: " + nodes.get(i).stream().filter(a -> newTopRow.contains(a)).toList());
      IO.println("<=2 real: " + newVals.stream().filter(a -> nodes.get(a).stream().filter(b -> !toBeIgnored.contains(b))
          .filter(c -> !newTopRow.contains(c)).count() <= 2).toList());
    }

    List<Integer> newValaah = newVals.stream().filter(a -> nodes.get(a).stream().filter(b -> !toBeIgnored.contains(b))
        .filter(c -> !newTopRow.contains(c)).count() <= 2).toList();
    IO.println(newValaah);
    int newVal = newValaah.get(0);
    IO.println("newVal: " + newVal + " - " + nodes.get(newVal));
    newTopRow.add(newVal);
    prevValue = newVal;
    count++;

  }

  IO.println("newTopRow: " + newTopRow);
  return List.copyOf(newTopRow);
}

int getMiddle(Set<Integer> corners, Map<Integer, Set<Integer>> nodes, int steps) {

  List<Map<Integer, Set<Integer>>> res = new ArrayList<>();

  for (int cornerId : corners) {
    Map<Integer, Set<Integer>> stepsToNodeId = new HashMap<>();
    res.add(stepsToNodeId);
    Set<Integer> seenNodeIds = new HashSet<>();
    // seenNodeIds.add(cornerId);
    stepsToNodeId.put(0, Set.of(cornerId));
    int currSteps = steps;

    Set<Integer> currNodes = Set.of(cornerId);
    while (currSteps > 0) {

      Set<Integer> newCurrNodes = new HashSet<>();
      for (int currNodeId : currNodes) {
        if (!seenNodeIds.contains(currNodeId)) {
          Set<Integer> adjacentNodes = nodes.get(currNodeId)
              .stream().filter(n -> !seenNodeIds.contains(n))
              .collect(Collectors.toSet());

          int dist = steps - currSteps + 1;

          Set<Integer> nodeIds = stepsToNodeId.getOrDefault(dist, new HashSet<>());

          nodeIds.addAll(adjacentNodes);

          stepsToNodeId.put(dist, nodeIds);

          newCurrNodes.addAll(adjacentNodes);
        }
      }
      seenNodeIds.addAll(currNodes);

      currNodes = newCurrNodes;

      currSteps--;
    }

  }

  List<Integer> potential = new ArrayList<>();
  for (Map<Integer, Set<Integer>> part : res) {
    potential.addAll(part.get(steps));
  }

  Map<Integer, Integer> potentialToCount = new HashMap<>();
  for (int potentialInt : potential) {
    int existingCount = potentialToCount.getOrDefault(potentialInt, 0);
    potentialToCount.put(potentialInt, existingCount + 1);
    if (existingCount + 1 == 4) {
      return potentialInt;
    }
  }

  IO.println(res);

  return -1;
}

String input = "./example.txt";
// String input = "./example2.txt";
// String input = "./input.txt";

void main() throws Exception {
  String inputStr = Files.readString(Path.of(input));

  int count = Arrays.asList(inputStr.split("[\n,-]")).stream()
      .filter(s -> !s.isBlank())
      .collect(Collectors.toSet()).size();

  int side = (int) Math.sqrt(count);
  int steps = side - 1;

  IO.println("Count: " + count);
  IO.println("Side: " + side);
  IO.println("Steps from corner: " + steps);

  List<String> inputList = Arrays.asList(inputStr.split("\n")).stream()
      .filter(s -> !s.isBlank())
      .toList();

  // IO.println("inputList: " + inputList);

  Map<Integer, Set<Integer>> nodes = new HashMap<>();

  for (String s : inputList) {
    List<String> lists = Arrays.asList(s.split("-"));

    int sfirst = Integer.parseInt(lists.get(0));

    for (String ssecondString : lists.get(1).split(",")) {
      int ssecond = Integer.parseInt(ssecondString);

      if (nodes.containsKey(sfirst)) {
        Set<Integer> set = nodes.get(sfirst);
        set.add(ssecond);
        nodes.put(sfirst, set);
      } else {
        Set<Integer> set = new HashSet<>();
        set.add(ssecond);
        nodes.put(sfirst, set);
      }
      if (nodes.containsKey(ssecond)) {
        Set<Integer> set = nodes.get(ssecond);
        set.add(sfirst);
        nodes.put(ssecond, set);
      } else {
        Set<Integer> set = new HashSet<>();
        set.add(sfirst);
        nodes.put(ssecond, set);
      }
    }
  }

  IO.println("nodes: " + nodes);

  Set<Integer> corners = new HashSet<>();
  for (Map.Entry<Integer, Set<Integer>> entry : nodes.entrySet()) {
    int id = entry.getKey();
    if (entry.getValue().size() == 2) {
      corners.add(id);
    }
  }

  assert corners.size() == 4;

  IO.println("corners: " + corners);

  IO.println("getMiddle:");

  int middleId = getMiddle(corners, nodes, steps);

  IO.println("Res: " + middleId);

  generateMap(corners, nodes, side, middleId);
}
