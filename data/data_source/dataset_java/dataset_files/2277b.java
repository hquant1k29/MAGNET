public class GPTCloneBench  {

 public static void main (String[] args)  {
	
    Scanner scanner = new Scanner (System.in);
		
    System.out.print ("Please enter the maximum: ");
		
    int max = scanner.nextInt ();
		
    System.out.print ("\t\tPlease enter the minimum: ");
		
    int min = scanner.nextInt ();
		
    System.out.print ("enter: ");
		
    Scanner lineInput = new Scanner (System.in);
		
    String word = lineInput.nextLine();
		
    String [] wordsInOrder = word.split ("\\s+");
		
    int lengthWord = wordsInOrder.length;
		
    if (lengthWord <= max && lengthWord >= min)  {
		
        System.out.println ("Your word count falls within the specified range!");
			
    
		} else  {
		
        System.out.println ("Your word count is not within the specified range!");
			
    
		}

	}


}