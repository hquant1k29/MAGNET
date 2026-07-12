public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    Scanner sc = new Scanner (System.in);
		
    System.out.print ("Please enter the maximum: ");
		
    int max = sc.nextInt ();
		
    System.out.print ("\t\tPlease enter the minimum: ");
		
    int min = sc.nextInt ();
		
    System.out.print ("enter: ");
		
    Scanner lineInput = new Scanner (System.in);
		
    String word = lineInput.nextLine();
		
    String [] sentences = word.split ("\\s+");
		
    int countSents = sentences.length;
		
    if (countSents <= max && countSents >= min)  {
		
        System.out.println ("Valid answer!");
			
    
		} else  {
		
        System.out.println ("Invalid answer!");
			
    
		}

	}


}