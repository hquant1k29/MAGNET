public class GPTCloneBench  {

public static void main (String [] args)  {
	
    String test = "The quick brown fox jumped over the lazy dog.";
		
    System.out.printf ("A: %d\nO: %d\nSpace: %d\nDot: %d",
                        Collections.frequency(Arrays.asList(test.split("")), "a") + Collections.frequency(Arrays.asList(test.split("")), "A"),
                        Collections.frequency(Arrays.asList(test.split("")), "o") + Collections.frequency(Arrays.asList(test.split("")), "O"),
                        Collections.frequency(Arrays.asList(test.split("")), " "),
                        Collections.frequency(Arrays.asList(test.split("")), "."));
		

	}


}