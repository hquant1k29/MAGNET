public class GPTCloneBench  {

public static void main(String[] args)  {
	
    int attemptCount = 0;
		
    String passwordInput;
		
    BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
		
    do  {
		
        System.out.println("Enter password: ");
			
        passwordInput = reader.readLine();
			
        attemptCount++;
			
        if (passwordInput.equals("admin"))  {
			
            System.out.println("Access granted");
				
            System.exit(0);
				
        
			}
    
		} while (attemptCount < 3);
		
    System.out.println("Access denied");
		

	}


}