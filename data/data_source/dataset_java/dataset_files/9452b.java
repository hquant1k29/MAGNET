public class GPTCloneBench  {

 public static void main (final String [] args) throws IOException  {
	
    Scanner sc = new Scanner(System.in);
		
    String userResponse;
		
    System.out.println ("Enter some text, or '" + EXIT_COMMAND + "' to quit");
		
    while (true)  {
		
        System.out.print ("><![CDATA[ ");
			
        userResponse = sc.nextLine();
			
        System.out.println (userResponse);
			
        if (userResponse.toLowerCase().equals (EXIT_COMMAND))  {
			
            System.out.println ("Exiting.");
				
            return;
				
        
			}
        System.out.println ("...response goes here...");
			
    
		}

	}


}