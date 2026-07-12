public class GPTCloneBench  {

public static void main (String [] args) throws InterruptedException, ExecutionException  {
	
   CompletableFuture < String > future = readPage();
		
   future.thenApply(page ->  {
		
        System.out.println (page);
			
        throw new IllegalArgumentException ("unexpected exception");
			
    
		}).handle((result, error) ->  {
		
        if(error != null)  {
			
            error.printStackTrace(System.err);
				
        
			}
        return null;
			
    
		});
		

	}


}