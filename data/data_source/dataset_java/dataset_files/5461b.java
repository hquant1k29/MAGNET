public class GPTCloneBench  {

public static void main (String [] args)  {
	
      String pass = "admin";
		
      int maxTry = 3;
		
      boolean success = false;
		
      while (maxTry > 0)  {
		
            Scanner input = new Scanner (System.in);
			
            System.out.print ("Insert the admin pass: ");
			
            String test = input.nextLine ();
			
            maxTry --;
			
            if (pass.equals (test))  {
			
                  success = true;
				
                  break;
				
            
			} else  {
			
                  System.out.print ("You have " + maxTry + " try(es): ");
				
            
			}
      
		}
      if (success)  {
		
            System.out.println ("Access granted");
			
      
		} else  {
		
            System.out.println ("Access denied");
			
      
		}

	}


}