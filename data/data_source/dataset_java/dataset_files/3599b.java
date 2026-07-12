public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    Scanner readInput = new Scanner (System.in);
		
    System.out.print ("Please enter the maximum: ");
		
    int max = readInput.nextInt ();
		
    System.out.print ("\t\tPlease enter the minimum: ");
		
    int min = readInput.nextInt ();
		
    System.out.print ("enter: ");
		
    Scanner lineInput = new Scanner (System.in);
		
    String word = lineInput.nextLine();
		
    String [] splitting = word.split ("\\s+");
		
    int countWords = splitting.length;
		
    if (countWords <= max && countWords >= min)  {
		
        System.out.println ("Amazing! You are in the correct range!");
			
    
		} else  {
		
        System.out.println ("Bah! You are outside the accepted range!");
			
    
		}

	}


}