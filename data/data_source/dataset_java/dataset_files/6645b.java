public class GPTCloneBench  {

public static void main(String...args) throws IOException  {
	
    BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
		
    System.out.println("Type anything. '" + EXIT_COMMAND + "' to leave");
		
    System.out.print("Your words: ");
		
    String command;
		
    while (!(command = reader.readLine()).equalsIgnoreCase(EXIT_COMMAND))  {
		
        System.out.println(command);
			
        System.out.println("...Processing...");
			
        System.out.print("Next command: ");
			
    
		}
    System.out.println("Exiting application...");
		

	}


}