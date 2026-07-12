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
		
    int randomNum = (int) (Math.random () * numTwo) + 1;
		
    if (randomNum < numOne)  {
		
        randomNum = numOne;
			
    
		}
    System.out.println ("Random number: " + randomNum);
		

	}


}