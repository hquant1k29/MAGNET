public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    int first, second;
		
    Scanner myScanner = new Scanner (System.in);
		
    System.out.println ("Enter first integer: ");
		
    int numOne;
		
    numOne = myScanner.nextInt ();
		
    System.out.println ("You have keyed in " + numOne);
		
    System.out.println ("Enter second integer: ");
		
    int numTwo;
		
    numTwo = myScanner.nextInt ();
		
    System.out.println ("You have keyed in " + numTwo);
		
    int randomNumber = numOne + (int)(Math.random () * (numTwo - numOne + 1));
		
    System.out.println ("Random number: " + randomNumber);
		

	}


}