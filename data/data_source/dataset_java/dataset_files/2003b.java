public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    Scanner keyboard = new Scanner (System.in);
		
    System.out.print ("Please enter the maximum: ");
		
    int max = keyboard.nextInt ();
		
    System.out.print ("\t\tPlease enter the minimum: ");
		
    int min = keyboard.nextInt ();
		
    System.out.print ("enter: ");
		
    Scanner lineInput = new Scanner (System.in);
		
    String word = lineInput.nextLine();
		
    String [] wordSpilt = word.split ("\\s+");
		
    int wCount = wordSpilt.length;
		
    if (wCount <= max && wCount >= min)  {
		
        System.out.println ("You passed the range test!");
			
    
		} else  {
		
        System.out.println ("You failed the range test!");
			
    
		}

	}


}