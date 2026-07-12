public class GPTCloneBench  {

public static void main(String[] args)  {
	
    String pass = "admin";
		
    int tryCount = 3;
		
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
    while(tryCount-- > 0) {
		
        System.out.println("Enter password: ");
			
        String input;
			
        try  {
			
        input = br.readLine();
				
        if(pass.equals(input)) {
				
            System.out.println("Access granted.");
					
            return;
					
        
				}
        
			} catch(IOException e)  {
			
        e.printStackTrace();
				
        
			}
    
		}
    System.out.println("Access denied.");
		

	}


}