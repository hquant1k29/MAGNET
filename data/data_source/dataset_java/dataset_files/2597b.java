public class GPTCloneBench  {

public static String validName3 (Scanner input, Scanner histogram)  {
	
    String user = "";
		
    String name = input.next ();
		
    if (histogram.findInLine (name) == null)  {
		
        System.out.println ("Name not found");
			
        user = validName3 (input, histogram);
			
    
		} else  {
		
        System.out.println ("This name exist");
			
    
		}
    return user;
		

	}


}