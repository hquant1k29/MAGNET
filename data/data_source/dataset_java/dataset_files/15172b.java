public class GPTCloneBench  {

public static void main (final String [] args) throws IOException  {
	
    BufferedReader br = new BufferedReader (new InputStreamReader (System.in));
		
    System.out.println ("Enter your command or '" + EXIT_COMMAND.toUpperCase() + "' to quit");
		
    String input;
		
    while (!(input = br.readLine ()).equalsIgnoreCase(EXIT_COMMAND))  {
		
        System.out.println ("You entered: " + input);
			
        System.out.println ("...response goes here...");
			
    
		}
    System.out.println ("Goodbye.");
		

	}


}