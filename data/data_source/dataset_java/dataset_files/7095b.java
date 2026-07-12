public class GPTCloneBench  {

 public static void main (final String [] args) throws IOException  {
	
    Scanner sc = new Scanner(System.in);
		
    String userInput;
		
    System.out.println ("Enter some text, or '" + EXIT_COMMAND + "' to quit");
		
    while (true)  {
		
        System.out.print ("><![CDATA[ ");
			
        userInput = sc.nextLine();
			
        System.out.println (userInput);
			
        if (userInput.equals (EXIT_COMMAND.toLowerCase()))  {
			
            System.out.println ("Exiting.");
				
            return;
				
        
			}
        System.out.println ("...response goes here...");
			
    
		}

	}


}