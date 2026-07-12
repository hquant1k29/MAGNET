public class GPTCloneBench  {

public static String validName4 (Scanner input, Scanner histogram)  {
	
    String user = "";
		
    String name = input.next ();
		
    if (histogram.findInLine (name) == null)  {
		
        System.out.println ("Name not found");
			
        user = validName4 (input, histogram);
			
    
		}
    else  {
		
        System.out.println ("This name exist");
			
        user = name;
			
    
		}
    return user;
		

	}


}