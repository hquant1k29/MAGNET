public class GPTCloneBench  {

public static void main (final String [] args) throws IOException  {
	
    BufferedReader nReader = new BufferedReader (new InputStreamReader (System.in));
		
    System.out.println ("Speak your mind. Enter '" + EXIT_COMMAND + "' to quit");
		
    while (true)  {
		
        System.out.print ("Enter your words: ");
			
        String input = nReader.readLine ();
			
        if (input.equalsIgnoreCase (EXIT_COMMAND))  {
			
            System.out.println ("Closing down.");
				
            break;
				
        
			}
        System.out.println ("Your words... " + input);
			
    
		}

	}


}