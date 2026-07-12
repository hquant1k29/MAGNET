public class GPTCloneBench  {

 public static String validName(Scanner input, Scanner histogram)  {
	
    String user = "";
		
    String name = input.next();
		
    while (histogram.hasNext())  {
		
        if (histogram.nextLine().equals(name))  {
			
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