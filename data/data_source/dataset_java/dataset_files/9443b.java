public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    String password = "admin";
		
    Scanner input = new Scanner (System.in);
		
    System.out.print ("Insert the admin pass: ");
		
    String test = input.nextLine ();
		
    int attempts = 0;
		
    while (attempts < 3)  {
		
        attempts++;
			
        System.out.print ("You have " + attempts + " try(es): ");
			
        if (password.equalsIgnoreCase(test))  {
			
            System.out.print("Access granted");
				
            break;
				
        
			} else if (attempts == 3)  {
			
            System.out.print("Access denied");
				
        
			} else  {
			
            test = input.nextLine();
				
        
			}
    
		}

	}


}