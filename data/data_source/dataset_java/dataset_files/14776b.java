public class GPTCloneBench  {

public static void main(String []args) {
	
    Console console = System.console();
		
    String pass = "admin";
		
    int tryCount = 3;
		
    while (tryCount-- > 0)  {
		
        char passwordArray[] = console.readPassword("Enter password: ");
			
        String test = new String(passwordArray);
			
        if (test.equals(pass))  {
			
            System.out.println("Access granted");
				
            return;
				
        
			} 
    
		}
    System.out.println("Access denied");
		

	}


}