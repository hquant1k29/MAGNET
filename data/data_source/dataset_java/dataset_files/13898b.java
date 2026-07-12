public class GPTCloneBench  {

public static void main(String [] args) throws IOException  {
	
    BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
		
    String input;
		
    do  {
		
        System.out.println("Enter some text, or 'exit' to quit");
			
        System.out.print("><![CDATA[ ");
			
        input = in.readLine();
			
        System.out.println(input);
			
        System.out.println("...response goes here...");
			
    
		} while (!input.equals(EXIT_COMMAND));
		
    System.out.println("Exiting.");
		

	}


}