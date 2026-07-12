public class GPTCloneBench  {

public static String validEntry (Scanner input, Scanner file)  {
	
    String user = "";
		
    String name = input.next ();
		
    if (file.findInLine (name) != null)  {
		
        System.out.println ("This entry exists");
			
    
		} else  {
		
        System.out.println ("Entry not found");
			
        user = validEntry (input, file);
			
    
		}
    return user;
		

	}


}