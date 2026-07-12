public class GPTCloneBench  {

public static void main(final String[] args)  {
	
    String input = "";
		
    while (!EXIT_COMMAND.equals(input = new Scanner(System.in).nextLine()))  {
		
        System.out.println("Enter some text, or 'exit' to quit");
			
        System.out.print("><![CDATA[ ");
			
        System.out.println(input);
			
        System.out.println("...response goes here...");
			
    
		}
    System.out.println("Exiting.");
		

	}


}