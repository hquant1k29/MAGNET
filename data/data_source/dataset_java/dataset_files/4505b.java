public class GPTCloneBench  {

 public static String validName (Scanner input, Scanner histogram)  {
	
    String user = "";
		
    String name = input.next();
		
    String hName = histogram.nextLine();
		
    if (hName.indexOf(name) >= 0)  {
		
        System.out.println("This name exist");
			
    
		} else  {
		
        System.out.println("Name not found");
			
        user = validName(input, histogram);
			
    
		}
    return user;
		

	}


}