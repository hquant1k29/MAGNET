public class GPTCloneBench  {

 public static String validName(Scanner input, Scanner histogram)  {
	
    String user = "";
		
    String name = input.next();
		
    boolean found = false;
		
    while (histogram.hasNext())  {
		
        if (histogram.nextLine().contains(name))  {
			
            found = true;
				
            break;
				
        
			}
    
		}
    if (found)  {
		
        System.out.println("This name exist");
			
    
		} else  {
		
        System.out.println("Name not found");
			
        user = validName(input, histogram);
			
    
		}
    return user;
		

	}


}