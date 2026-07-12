public class GPTCloneBench  {

public static void main (String [] args)  {
	
    String pass = "admin";
		
    Scanner input = new Scanner (System.in);
		
    System.out.print ("Insert the admin pass: ");
		
    String test = input.nextLine ();
		
    int tries = 1;
		
    while (tries <= 3)  {
		
        if (pass.equals (test))  {
			
            System.out.print ("Access granted");
				
            break;
				
        
			} else  {
			
            System.out.print ("You have " + tries + " try(es): ");
				
            test = input.nextLine ();
				
            tries++;
				
            if (tries == 4)  {
				
                System.out.print ("Access denied");
					
            
				}
        
			}
    
		}

	}


}