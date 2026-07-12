public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    String pass = "admin";
		
    Scanner input = new Scanner (System.in);
		
    System.out.print ("Insert the admin pass: ");
		
    String test = input.nextLine ();
		
     
    if (pass.equals (test))  {
		
        System.out.println ("Access granted");
			
    
		} else  {
		
        int attempts = 1;
			
        while (attempts <= 3 ) {
			
            System.out.print ("You have " + attempts + " try(es): ");
				
            test = input.nextLine ();
				
            if (pass.equals (test)) {
				
                System.out.println ("Access granted");
					
                break;
					
            
				} else if (attempts == 3) {
				
                System.out.println ("Access denied");
					
            
				}
            attempts++;
				
        
			}
    
		}

	}


}