public class GPTCloneBench  {

public static void main(String []args) {
	
    Console console = System.console();
		
    String pass = "admin";
		
    int tryCount = 3;
		
    while (tryCount-- > 0)  {
		
        String password = new String(console.readPassword("Enter password: "));
			
        if (pass.equals(password))  {
			
            System.out.println("Access granted");
				
            return;
				
        
			} 
    
		}
    System.out.println("Access denied");
		

	}


}