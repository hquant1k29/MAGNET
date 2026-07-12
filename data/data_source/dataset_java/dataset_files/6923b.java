public class GPTCloneBench  {

 public static void main (final String [] args) throws IOException  {
	
    BufferedReader br = new BufferedReader (new InputStreamReader (System.in));
		
    String userInput;
		
    System.out.println ("Enter some text, or '" + EXIT_COMMAND + "' to quit");
		
    while (true)  {
		
        System.out.print ("><![CDATA[ ");
			
        userInput = br.readLine().toLowerCase();
			
        System.out.println (userInput);
			
        if (userInput.equals (EXIT_COMMAND))  {
			
            System.out.println ("Exiting.");
				
            return;
				
        
			}
        System.out.println ("...response goes here...");
			
    
		}

	}


}