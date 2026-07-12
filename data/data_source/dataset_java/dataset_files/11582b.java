public class GPTCloneBench  {

public static final void main(String...aArgs)  {
	
    System.out.println("Generating 10 random integers in range 1..10.");
		
    List<Integer> randomNumbers = new Random().ints(1, 11).limit(10).boxed().collect(Collectors.toList());
		
    randomNumbers.forEach(System.out::println);
		
    System.out.println("Done");
		

	}


}