public class GPTCloneBench  {

public static void main (final String [] args) throws IOException  {
	
    Scanner scanner = new Scanner(System.in);
		
    System.out.println ("Enter some text, or type '" + EXIT_COMMAND + "' to exit");
		
    String input;
		
    while (!(input = scanner.nextLine()).equalsIgnoreCase(EXIT_COMMAND))  {
		
        System.out.println ("<" + input + ">");
			
        System.out.println ("...Message Saved...");
			
    
		}
    System.out.println ("Exiting Application...");
		
    scanner.close();
		

	}


}