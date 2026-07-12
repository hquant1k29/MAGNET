public class GPTCloneBench  {

public static final void main(String...aArgs)  {
	
    log("Generating 10 random integers in range 1..10.");
		
    IntStream.range(1, 11).map(i -> new Random().nextInt(10) + 1).forEach(System.out::println);
		
    log("Done");
		

	}


}