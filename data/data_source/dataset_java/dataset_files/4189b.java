public class GPTCloneBench  {

 public static String validName (Scanner input, Scanner histogram)  {
	
    String user = "";
		
    String name = input.nextInt();
		
    if (histogram.scan(name) != null)  {
		
        System.out.println ("This name exist");
			
    
		} else  {
		
        System.out.println ("Name not found");
			
        user = validName (input, histogram);
			
    
		}
    return user;
		

	}


}