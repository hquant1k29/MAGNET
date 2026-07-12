 
public class Main  {

    public static void main(String[] args)  {
	
        String pass = "admin";
		
        Scanner sc = new Scanner(System.in);
		
        int attempts = 0;
		
        while (attempts < 3)  {
		
            System.out.println("Enter Password");
			
            String enteredPass = sc.nextLine();
			
            if (!enteredPass.equals(pass))  {
			
                attempts++;
				
                System.out.println("You have " + (3 - attempts) + " tries left");
				
            
			} else  {
			
                System.out.println("Access granted");
				
                break;
				
            
			}
        
		}
        if (attempts == 3)  {
		
            System.out.println("Access denied");
			
        
		}
    
	}

}
