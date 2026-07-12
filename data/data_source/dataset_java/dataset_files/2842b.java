public class GPTCloneBench  {

 public static String validName (Scanner input, Scanner histogram)  {
	
    String user = "";
		
    int index = input.nextInt();
		
    if (histogram.findWithinHorizon(index, 0) != null)  {
		
        System.out.println ("This name exist");
			
    
		} else  {
		
        System.out.println ("Name not found");
			
        user = validName (input, histogram);
			
    
		}
    return user;
		

	}


}