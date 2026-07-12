public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    String correctPassword = "admin";
		
    int maxTries = 3;
		
    boolean success = false;
		
    Scanner input = new Scanner (System.in);
		
 
    System.out.print ("Insert the admin password: ");
		
    for (int i = 1;
		 i <= maxTries;
		 i++)  {
		
        String userPassword = input.nextLine ();
			
        if (! correctPassword.equals (userPassword))  {
			
            System.out.println ("You have " + (maxTries - i) + " more tries left.");
				
        
			}
        else  {
			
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