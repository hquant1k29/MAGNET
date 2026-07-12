public class GPTCloneBench  {

public static void main (String [] args)  {
	
    Console console = System.console();
		
    if (console != null)  {
		
        SortNames sortNames = new SortNames (console);
			
        sortNames.run();
			
    
		} else  {
		
        throw new IllegalStateException("No console available");
			
    
		}

	}


}