public class GPTCloneBench  {

 public static void main (final String [] args) throws IOException  {
	
    BufferedReader br = new BufferedReader (new InputStreamReader (System.in));
		
    String commandInput;
		
    System.out.println ("Enter some text, or '" + EXIT_COMMAND + "' to quit");
		
    while (true)  {
		
        System.out.print ("><![CDATA[ ");
			
        commandInput = br.readLine();
			
        System.out.println (commandInput);
			
        if (commandInput.equalsIgnoreCase(EXIT_COMMAND))  {
			
            System.out.println ("Exiting.");
				
            return;
				
        
			}
        System.out.println ("...response goes here...");
			
    
		}

	}


}