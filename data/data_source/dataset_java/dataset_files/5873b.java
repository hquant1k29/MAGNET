public class GPTCloneBench  {

public static int main (final String [] args)  {
	
    final Console console = System.console ();
		
    if (console != null)  {
		
        final SortNames sortNames = new SortNames (console);
			
        return sortNames.exec ();
			
    
		} else  {
		
        System.err.println ("Sorry, no console.");
			
        System.exit (1);
			
    
		}
    return 0;
		

	}


}