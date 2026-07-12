public class GPTCloneBench  {

 public static String validName (Scanner input, Scanner histogram)  {
	
    String user = "";
		
    char name = input.nextLine();
		
    if (histogram.findWithinHorizon(name, 0) != null)  {
		
        System.out.println ("This name exist");
			
    
		} else  {
		
        System.out.println ("Name not found");
			
        user = validName (input, histogram);
			
    
		}
    return user;
		

	}


}