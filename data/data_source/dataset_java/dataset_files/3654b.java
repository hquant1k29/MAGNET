public class GPTCloneBench  {

public static void main (String [] args)  {
	
    String pass = "admin";
		
    Scanner input = new Scanner (System.in);
		
    System.out.print ("Insert the admin pass: ");
		
    String test = input.nextLine ();
		
    if (pass.equals (test))  {
		
        System.out.print ("Access granted");
			
    
		} else  {
		
        int numTries = 3;
			
        for (int i = 1;
			
        i < numTries;
			 i ++)  {
			
            System.out.print ("You have " + i + " try(es): ");
				
            test = input.nextLine ();
				
            if (pass.equals (test))  {
				
                System.out.print ("Access granted");
					
                break;
					
            
				} else if (i == numTries - 1)  {
				
                System.out.print ("Access denied");
					
            
				}
        
			}
    
		}

	}


}