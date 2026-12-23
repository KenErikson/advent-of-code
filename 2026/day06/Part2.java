import java.io.File;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.stream.Collector;

void generateMap(Set<Integer> corners, Map<Integer, Set<Integer>> nodes, int side, int middleId){

  int cornerIdStart = corners.iterator().next();

  IO.println("cornerIdStart: " + cornerIdStart);


}

int getMiddle(Set<Integer> corners, Map<Integer, Set<Integer>> nodes, int steps ) {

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
  for(Map<Integer,Set<Integer>> part: res ){
      potential.addAll(part.get(steps));
  }

  Map<Integer,Integer> potentialToCount = new HashMap<>();
  for (int potentialInt: potential){
    int existingCount = potentialToCount.getOrDefault(potentialInt,0);
    potentialToCount.put(potentialInt, existingCount + 1);
    if (existingCount + 1 == 4){
      return potentialInt;
    }
  }

  IO.println(res);


  return -1;
}

// String input = "./example.txt";
String input = "./input.txt";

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

  IO.println("inputList: " + inputList);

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

  generateMap(corners,nodes,side,middleId);
}
