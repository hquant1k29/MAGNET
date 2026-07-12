public class GPTCloneBench  {

public static void main(String[] args)  {
	
    String password = "admin";
		
    Scanner input = new Scanner(System.in);
		
    for (int i = 0;
		 i < 3;
		 i++)  {
		
        System.out.print("Insert the admin pass: ");
			
        String enteredPassword = input.next();
			
        if (enteredPassword.equals(password))  {
			
            System.out.print("Access granted");
				
            break;
				
        
			} else if (i < 2)  {
			
            System.out.println("You have " + (2 - i) + " try(es) left. ");
				
        
			} else  {
			
            System.out.println("Access denied");
				
        
			}
    
		}

	}


}