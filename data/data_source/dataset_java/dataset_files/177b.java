public class GPTCloneBench  {

 public static void main (final String [] args) throws IOException  {
	
    BufferedReader br = new BufferedReader (new InputStreamReader (System.in));
		
    System.out.println ("Input some data, or type '" + EXIT_COMMAND + "' to stop the program");
		
    while (true)  {
		
        System.out.print ("><![CDATA[ ");
			
        String input = br.readLine ();
			
        System.out.println (input);
			
        if (input.length () == EXIT_COMMAND.length () && input.toLowerCase ().equals (EXIT_COMMAND))  {
			
            System.out.println ("Terminating process...");
				
            return;
				
        
			}
        System.out.println ("...your response is displayed here...");
			
    
		}

	}


}