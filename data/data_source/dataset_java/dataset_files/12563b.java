public class GPTCloneBench  {

    
public static void main(String [] args)  {
	
    Optional<Console> console = Optional.ofNullable(System.console());
		
    console.ifPresentOrElse(c ->  {
		
        SortNames sortNames = new SortNames(c);
			
        sortNames.run();
			
    
		}, () ->  {
		
        System.err.println("Sorry, no console.");
			
        System.exit(1);
			
    
		});
		

	}


}