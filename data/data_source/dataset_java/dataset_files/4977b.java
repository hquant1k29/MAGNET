public class GPTCloneBench  {

public static void main (String [] args)  {
	
    String pass = "admin";
		
    int maxTry = 3;
		
    boolean success = false;
		
    BufferedReader reader = new BufferedReader (new InputStreamReader (System.in));
		
    System.out.print ("Insert the admin pass: ");
		
    String test = reader.readLine ();
		
    while (maxTry > 0)  {
		
        maxTry --;
			
        if (! pass.equals (test))  {
			
            System.out.print ("You have " + maxTry + " try(es): ");
				
            test = reader.readLine ();
				
        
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