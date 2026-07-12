public class GPTCloneBench  {

public static void main(String[] args) throws IOException  {
	
    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
		
    System.out.println("Command me or '" + EXIT_COMMAND + "' quits");
		
    String command;
		
    do  {
		
        System.out.print("Command? ");
			
        command = bufferedReader.readLine();
			
        System.out.println("Your command: " + command);
			
        System.out.println("... Running command ...");
			
    
		} while (!EXIT_COMMAND.equalsIgnoreCase(command));
		
    System.out.println("Exited.");
		

	}


}