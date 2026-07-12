public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    String pass = "admin";
		
    Scanner input = new Scanner (System.in);
		
    System.out.print ("Insert the admin pass: ");
		
    String test = input.nextLine ();
		
    if (pass.equals (test))  {
		
        System.out.print ("Access granted");
			
    
		} else  {
		
        int attempts = 0;
			
        do  {
			
            attempts++;
				
            System.out.println("You have " + attempts + " try(es): ");
				
            test = input.nextLine ();
				
            if (pass.equals(test))  {
				
                System.out.println("Access granted");
					
            
				} 
            if (attempts == 3)  {
				
                System.out.println("Access denied");
					
            
				}   	
        
			} while (attempts < 3);
			
    
		}

	}


}