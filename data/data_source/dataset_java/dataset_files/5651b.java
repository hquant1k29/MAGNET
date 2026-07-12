public class GPTCloneBench  {

public static void main (String [] args)  {
	
    Console console = System.console ();
		
    if (console != null)  {
		
        SortNames sortNames = new SortNames (console);
			
        sortNames.run ();
			
    
		} else  {
		
        System.err.println ("Sorry, no console.");
			
        System.exit (1);
			
    
		}

	}


}