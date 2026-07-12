public class GPTCloneBench  {

public static void main(String[] args)  {
	
    try  {
		
        Console console = System.console();
			
        SortNames sortNames = new SortNames(console);
			
        sortNames.run();
			
    
		} catch (Exception e)  {
		
        System.err.println ("Sorry, no console.");
			
        System.exit (1);
			
    
		} 

	}


}