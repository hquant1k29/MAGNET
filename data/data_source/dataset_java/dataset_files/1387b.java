public class GPTCloneBench  {

 public static String validName (Scanner input, Scanner histogram)  {
	
    String user = "";
		
    String name = input.next ();
		
    String tmp = "";
		
    boolean test = false;
		
    while (histogram.hasNextLine ())  {
		
        user = histogram.nextLine();
			
        tmp += user + " ";
			
        if (name.equalsIgnoreCase (user))  {
			
            test = true;
				
            break;
				
        
			} else  {
			
            test = false;
				
        
			}
    
		}
    if (! test)  {
		
        System.out.println ("Name not found");
			
        user = validName (input, new Scanner (histogram.next()));
			
    
		}
    return user;
		

	}


}