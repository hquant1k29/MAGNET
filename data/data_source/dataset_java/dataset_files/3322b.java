public class GPTCloneBench  {

public static void main (String [] args)  {
	
    int first, second;
		
    Console c = System.console();
		
    System.out.println ("Enter first integer: ");
		
    int numOne;
		
    numOne = Integer.parseInt (c.readLine());
		
    System.out.println ("You have keyed in " + numOne);
		
    System.out.println ("Enter second integer: ");
		
    int numTwo;
		
    numTwo = Integer.parseInt (c.readLine());
		
    System.out.println ("You have keyed in " + numTwo);
		
    Random randomizer = new Random ();
		
    int num = (int) (Math.random () * numTwo);
		
    System.out.println ("Random number: " + ((num > numOne) ? num : numOne + num));
		

	}


}