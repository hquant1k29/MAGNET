public class GPTCloneBench  {

 public static void main(final String[] args) throws IOException  {
	
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
    System.out.println("Enter some text, or 'exit' to quit");
		
    while (true)  {
		
        System.out.print("><![CDATA[ ");
			
        String input = br.readLine();
			
        System.out.println(input);
			
        if (input.toLowerCase().equals("exit"))  {
			
            System.out.println("Leaving the program.");
				
            return;
				
        
			}
        System.out.println("...response goes here...");
			
    
		}

	}


}