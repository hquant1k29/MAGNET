public class GPTCloneBench  {

public static void main(String[] args) throws IOException  {
	
    BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
		
    System.out.println("Express yourself or '" + EXIT_COMMAND + "' to exit");
		
    String userType;
		
    while (true)  {
		
        System.out.print("Enter: ");
			
        userType = reader.readLine();
			
        System.out.println(userType);
			
        if (userType.equalsIgnoreCase(EXIT_COMMAND))  {
			
            System.out.println("Bye.");
				
            return;
				
        
			}
        System.out.println("-- Recorded --");
			
    
		}

	}


}