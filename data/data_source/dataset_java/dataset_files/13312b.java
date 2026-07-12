public class GPTCloneBench  {

public static void main (String...args )throws IOException  {
	
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
    System.out.println("Start typing or '"+ EXIT_COMMAND +"' to stop");
		
    for(String input = "";
		 !input.equalsIgnoreCase(EXIT_COMMAND);
		 
                          System.out.println("...reply..."))  {
		
        System.out.print("Input: ");
			
        input = br.readLine();
			
        System.out.println(input);
			
    
		}
    System.out.println("Quitting...");
		

	}


}