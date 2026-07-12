public class GPTCloneBench  {

public static void main(String[] args) throws IOException  {
	
    BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
		
    System.out.println("Enter command or '" + EXIT_COMMAND + "' to stop");
		
    String s;
		
    while (!(s = reader.readLine()).equalsIgnoreCase(EXIT_COMMAND))  {
		
        System.out.println("Your command: " + s);
			
        System.out.println("...Response...");
			
    
		}
    System.out.println("Exiting now...");
		

	}


}