public class GPTCloneBench  {

 public static String validName(Scanner input, Scanner histogram)  {
	
    String user = "";
		
    String name = input.next();
		
    while (histogram.hasNext())  {
		
        if (histogram.findWithinHorizon(name, 0) != null)  {
			
            System.out.println("This name exist");
				
            break;
				
        
			} else  {
			
            System.out.println("Name not found");
				
            user = validName(input, histogram);
				
        
			}
    
		}
    return user;
		

	}


}