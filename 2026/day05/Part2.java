import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

enum Action{
  APPEND,
  MULT,
  DIV,
  SWAP,
  OCT,
  BKSP
  ;

}

record ActionRecord( Action action, List<Integer> ints){

  public boolean canEditStartingZero(){
    if (action.equals(Action.BKSP) || action.equals(Action.OCT)){
      return false;
    }
    if (action.equals(Action.SWAP) && ints.get(0) != 0) {
      return false;
    }
    if (action.equals(Action.MULT) || action.equals(Action.DIV)){
      return false;
    }
    if (action.equals(Action.APPEND) && ints.get(0) == 0){
      return false;
    }
    return true;
  }

  public static ActionRecord of( String actionString ){

    if (actionString.isBlank()){
      return null;
    }

    Action action = switch( actionString ){
      case String s when s.startsWith("oct") -> Action.OCT;
      case String s when s.startsWith("bksp") -> Action.BKSP;
      case String s when s.startsWith("*") -> Action.MULT;
      case String s when s.startsWith("/") -> Action.DIV;
      case String s when s.contains("->") -> Action.SWAP;
      default -> Action.APPEND;
    };

    IO.println(actionString);
    IO.println(Arrays.asList(actionString.split("[^0-9]")));
    List<Integer> ints = Arrays.asList(actionString.split("[^0-9]")).stream()
      .filter(s -> !s.isBlank())
      .mapToInt(i -> Integer.parseInt(i))
      .mapToObj(i -> Integer.valueOf(i))
      .toList();

    return of(action, ints);
    // return of(action, List.of());
  }

  public static ActionRecord of( Action action, List<Integer> ints){

    assert !action.equals(Action.APPEND) || ints.size() == 1;
    assert !action.equals(Action.MULT) || ints.size() == 1;
    assert !action.equals(Action.DIV) || ints.size() == 1;
    assert !action.equals(Action.SWAP) || ints.size() == 2;
    assert !action.equals(Action.OCT) || ints.size() == 0;
    assert !action.equals(Action.BKSP) || ints.size() == 0;

    return new ActionRecord(action, ints);
  }
}

static String EXAMPLE = "[9] [*9] [/2] [1->9] [oct] [bksp]";
static int EXAMPLE_EXPECTED = 35332647;
static String INPUT = "[6] [oct] [*5] [0->3] [1->9] [*9] [bksp] [/2] [9]";


int getOctNumber( int number ){
  return Integer.valueOf(Integer.toOctalString(number));
}

int doAction( ActionRecord rec, int number ){
  if (number == 0 && !rec.canEditStartingZero()){
    return 0;
  }

  return switch(rec.action){
    case Action.APPEND -> Integer.parseInt( String.valueOf(number) + String.valueOf(rec.ints().getFirst()) );
    case Action.MULT -> number * rec.ints().getFirst();
    case Action.DIV -> number / rec.ints().getFirst();
    case Action.SWAP -> Integer.valueOf(String.valueOf(number).replaceAll(String.valueOf(rec.ints().getFirst()), String.valueOf(rec.ints().getLast())));
    case Action.OCT -> getOctNumber(number);
    case Action.BKSP -> number < 9 ? 0 : number / 10;
  };
}

Set<Integer> getPossibleNumbers(List<ActionRecord> possibleActions, List<ActionRecord> currentList, Set<Integer> currentPossibleNumbers ){
  Set<Integer> newPossibleNumbers = new HashSet<>();

  // IO.println(currentList);

  List<ActionRecord> actionsWithChange = new ArrayList<>();

  for (ActionRecord rec: possibleActions){
    List<ActionRecord> newCurrentList = new ArrayList<>(currentList);
    newCurrentList.add(rec);

    int number = 0;

    for (ActionRecord doAction: newCurrentList){
      int prevNumber = number;

      number = doAction(doAction, number);

      if (number > 9999){
        number = prevNumber;
      }
      if (!currentPossibleNumbers.contains(number)){
        newPossibleNumbers.add(number);
        actionsWithChange.add(rec);
        // IO.println("rec success: " + rec);
      }
    }
  }

  if( newPossibleNumbers.isEmpty() ){
    return Set.of();
  }


  newPossibleNumbers.addAll(currentPossibleNumbers);
  for (ActionRecord rec: actionsWithChange){
    List<ActionRecord> newCurrentList = new ArrayList<>(currentList);
    newCurrentList.add(rec);
    newPossibleNumbers.addAll( getPossibleNumbers(possibleActions, List.copyOf(newCurrentList), Set.copyOf(newPossibleNumbers)));
  }
  return Set.copyOf(newPossibleNumbers);
}

void main(){

  IO.println(EXAMPLE);


  IO.println(Arrays.asList(EXAMPLE.split("[\\[\\] ]+")).stream().filter(s -> !s.isBlank()).toList());
  IO.println();

  List<ActionRecord> actionRecords = Arrays.asList(INPUT.split("[\\[\\] ]+")).stream()
    .filter(s -> !s.isBlank())
    .map(ActionRecord::of)
    .filter(a -> a != null)
    .toList();

  Set<Integer> possibleNumbers = new HashSet<>();


  for (ActionRecord rec: actionRecords){
    if (rec.canEditStartingZero()){
      List<ActionRecord> startingList = new ArrayList<>();
      startingList.add(rec);
      possibleNumbers.addAll( getPossibleNumbers(actionRecords, List.copyOf(startingList), Set.copyOf(possibleNumbers)));
    }
  }

  IO.println(possibleNumbers);
  IO.println("Result: " + possibleNumbers.stream().mapToInt(i->i).sum());
  IO.println("Expected: " + EXAMPLE_EXPECTED);



}
