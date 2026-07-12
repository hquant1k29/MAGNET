public class GPTCloneBench  {

public static void main (String [] args)  {
	
    String pass = "admin";
		
    int maxTry = 3;
		
    boolean success = false;
		
    Console console = System.console();
		
    System.out.print ("Insert the admin pass: ");
		
    String test = console.readLine ();
		
    while (maxTry > 0)  {
		
        maxTry --;
			
        if (! pass.equals (test))  {
			
            System.out.print ("You have " + maxTry + " try(es): ");
				
            test = console.readLine ();
				
        
			} else  {
			
            success = true;
				
            break;
				
        
			}
    
		}
    if (success)  {
		
        System.out.println ("Access granted");
			
    
		} else  {
		
        System.out.println ("Access denied");
			
    
		}

	}


}