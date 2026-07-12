public class GPTCloneBench  {

 public static void main (final String [] args) throws IOException  {
	
    BufferedReader br = new BufferedReader (new InputStreamReader (System.in));
		
    System.out.println ("Type something, or '" + EXIT_COMMAND + "' to exit the program");
		
    while (true)  {
		
        System.out.print ("><![CDATA[ ");
			
        String input = br.readLine ();
			
        System.out.println (input);
			
        if (input.length () == EXIT_COMMAND.length () && input.toLowerCase ().equals (EXIT_COMMAND))  {
			
            System.out.println ("Closing program.");
				
            return;
				
        
			}
        System.out.println ("...response is given below...");
			
    
		}

	}


}