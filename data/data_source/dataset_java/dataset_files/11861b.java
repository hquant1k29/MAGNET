public class GPTCloneBench  {

public static void main(String[] args)  {
	
    String pass = "mySecretPass";
		
    int maxAttempts = 3;
		
    boolean isSuccess = false;
		
    Scanner in = new Scanner(System.in);
		
    System.out.print("Enter password: ");
		
    String inputPass = in.nextLine();
		
    for(int i = 0;
		 i < maxAttempts;
		 i++) {
		
        if(pass.equalsIgnoreCase(inputPass)) {
			
            isSuccess = true;
				
            break;
				
        
			}
        System.out.print("Remaining attempt(s) " + (maxAttempts - i - 1) + ": ");
			
        inputPass = in.nextLine();
			
    
		}
    System.out.println(isSuccess ? "Login successful!" : "Login failed!");
		

	}


}