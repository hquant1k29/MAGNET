public class GPTCloneBench  {

public static void Main (final String [] args) throws IOException  {
	
    BufferedReader br = new BufferedReader (new InputStreamReader (System.in));
		
    Console.WriteLine ("Enter some text, or '" + EXIT_COMMAND + "' to quit");
		
    while (true)  {
		
        Console.Write ("><![CDATA[ ");
			
        String input = br.readLine ();
			
        Console.WriteLine (input);
			
        if (input.length () == EXIT_COMMAND.length () && input.toLowerCase ().equals (EXIT_COMMAND))  {
			
            Console.WriteLine ("Exiting.");
				
            return;
				
        
			}
        Console.WriteLine ("...response goes here...");
			
    
		}

	}


}