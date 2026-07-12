public class GPTCloneBench  {

public static void main(String[] args) throws IOException  {
	
    String pass = "admin";
		
    BufferedReader reader =  new BufferedReader(new InputStreamReader(System.in));
		
    System.out.println("Enter admin password :");
		
    String userPass = reader.readLine();
		
    if(userPass.equals(pass)) {
		
        System.out.println("Access granted");
			
    
		} else {
		
        int attempts = 1;
			
        while(attempts<3 && !userPass.equals(pass)) {
			
            System.out.println("You have "+(3-attempts)+" attempts left");
				
            userPass = reader.readLine();
				
            attempts++;
				
            if(userPass.equals(pass)) {
				
                System.out.println("Access granted");
					
            
				}
        
			}
        if(!userPass.equals(pass)) {
			
            System.out.println("Access denied");
				
        
			}
    
		}

	}


}