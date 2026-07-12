public class GPTCloneBench  {

public static void main (String [] args)  {
	
    String pass = "admin";
		
    Scanner input = new Scanner (System.in);
		
    System.out.print ("Insert the admin pass: ");
		
    String test = input.nextLine ();
		
    int tries = 0;
		
    do  {
		
        tries++;
			
        if (pass.equals (test))  {
			
            System.out.print ("Access granted");
				
            break;
				
        
			} else  {
			
            System.out.print ("You have " + tries + " try(es): ");
				
            test = input.nextLine ();
				
            if (tries == 3)  {
				
                System.out.print ("Access denied");
					
            
				}
        
			}
    
		} while (tries < 3);
		

	}


}