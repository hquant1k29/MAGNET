public class GPTCloneBench  {

public static void main(final String[] args)  {
	
    BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
		
    String input;
		
    try  {
		
        while (true)  {
			
            System.out.println("Enter some text, or 'exit' to quit");
				
            System.out.print("><![CDATA[ ");
				
            input = reader.readLine();
				
            System.out.println(input);
				
            if ("exit".equalsIgnoreCase(input.trim()))  {
				
                System.out.println("Exiting.");
					
                break;
					
            
				}
            System.out.println("...response goes here...");
				
        
			}
    
		} catch (IOException e)  {
		
        e.printStackTrace();
			
    
		}

	}


}