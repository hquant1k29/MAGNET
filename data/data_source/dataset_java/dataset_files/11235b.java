public class GPTCloneBench  {

public static void main(String[] args)  {
	
    Console console = System.console();
		
    int attempts = 3;
		
    do  {
		
        char passwordArray[] = console.readPassword("Enter the admin password: ");
			
        String password = new String(passwordArray);
			
        if ("admin".equals(password))  {
			
            System.out.println("Access granted");
				
            return;
				
        
			} else  {
			
            attempts--;
				
        
			}
    
		} while(attempts > 0);
		
    System.out.println("Access denied");
		

	}


}