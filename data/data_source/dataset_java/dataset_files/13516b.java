public class GPTCloneBench  {

public static void main (String [] args)  {
	
    IntStream ints = new Random().ints(1, 5, 10);
		
    System.out.println(ints.findFirst().getAsInt());
		

	}


}