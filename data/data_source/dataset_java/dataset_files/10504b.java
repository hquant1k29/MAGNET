public class GPTCloneBench  {

public static void main (final String [] args) throws IOException  {
	
    System.out.println ("Type something or '" + EXIT_COMMAND + "' to close");
		
    try (BufferedReader br = new BufferedReader (new InputStreamReader (System.in));
		)  {
		
        String input;
			
        do  {
			
            input = br.readLine ();
				
            System.out.println ("You typed: " + input);
				
        
			} while (!EXIT_COMMAND.equalsIgnoreCase(input));
			
        System.out.println ("Goodbye!");
			
    
		}

	}


}