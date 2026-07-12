public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    String pass = "admin";
		
    Scanner input = new Scanner (System.in);
		
    System.out.print ("Insert the admin pass: ");
		
    String test = input.nextLine ();
		
    int attempts = 1;
		
    if (pass.equals (test))  {
		
        System.out.print ("Access granted");
			
    
		} else  {
		
        while (attempts <= 3 ) {
			
            System.out.print ("You have " + attempts + " try(es): ");
				
            test = input.nextLine ();
				
            if (pass.equals (test))  {
				
                System.out.print ("Access granted");
					
                break;
					
            
				}
            attempts ++;
				
            if (attempts == 3)  {
				
                System.out.print ("Access denied");
					
            
				}
        
			}
    
		}

	}


}