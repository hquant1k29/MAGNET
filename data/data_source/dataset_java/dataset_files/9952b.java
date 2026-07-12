public class GPTCloneBench  {

public static final void main(String...aArgs)  {
	
    log("Generating 10 random integers in range 1..10.");
		
    new Random().ints(10, 1, 11).forEach(System.out::println);
		
    log("Done");
		

	}


}