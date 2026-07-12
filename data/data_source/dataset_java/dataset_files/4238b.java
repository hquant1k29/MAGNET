public class GPTCloneBench  {

 public static void main (final String [] args) throws IOException  {
	
    BufferedReader br = new BufferedReader (new InputStreamReader (System.in));
		
    System.out.println ("Reveal some input, or enter '" + EXIT_COMMAND + "' to stop the program");
		
    while (true)  {
		
        System.out.print ("><![CDATA[ ");
			
        String input = br.readLine ();
			
        System.out.println (input);
			
        if (input.length () == EXIT_COMMAND.length () && input.toLowerCase ().equals (EXIT_COMMAND))  {
			
            System.out.println ("Program is terminating...");
				
            return;
				
        
			}
        System.out.println ("...your response will appear here...");
			
    
		}

	}


}