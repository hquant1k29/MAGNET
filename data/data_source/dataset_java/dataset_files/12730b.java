public class GPTCloneBench  {

public static final void main(String...aArgs)  {
	
    System.out.println("Generating 10 random integers in range 1..10.");
		
    SplittableRandom randomNumbers = new SplittableRandom();
		
    randomNumbers.ints(10, 1, 11).forEach(System.out::println);
		
    System.out.println("Done");
		

	}


}