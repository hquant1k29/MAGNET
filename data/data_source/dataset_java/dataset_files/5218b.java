public class GPTCloneBench  {

 public static void main(final String[] args) throws IOException  {
	
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
    System.out.println("Write something, or '" + EXIT_COMMAND + "' to quit");
		
    while (true)  {
		
        System.out.print("><![CDATA[ ");
			
        String input = br.readLine();
			
        System.out.println(input);
			
        if (input.equals("exit"))  {
			
            System.out.println("Shutting down program.");
				
            return;
				
        
			}
        System.out.println("...response goes here...");
			
    
		}

	}


}