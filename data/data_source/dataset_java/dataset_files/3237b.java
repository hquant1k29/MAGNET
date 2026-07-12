public class GPTCloneBench  {

public static void main (String [] args)  {
	
    int first, second;
		
    Scanner myScanner = new Scanner (System.in);
		
    System.out.println ("Insert integer one: ");
		
    int numOne;
		
    numOne = myScanner.nextInt ();
		
    System.out.println ("You entered " + numOne);
		
    System.out.println ("Insert integer two: ");
		
    int numTwo;
		
    numTwo = myScanner.nextInt ();
		
    System.out.println ("You entered " + numTwo);
		
    Random generator = new Random ();
		
    int num = (int) (Math.random () * numTwo);
		
    System.out.println ("Random number: " + ((num > numOne) ? num : numOne + num));
		

	}


}