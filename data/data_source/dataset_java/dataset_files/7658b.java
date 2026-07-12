public class GPTCloneBench  {

public static void main (String [] args) throws InterruptedException, ExecutionException  {
	
    CompletableFuture < String > future = readPage();
		
    CompletableFuture < Void > future2 = future.whenComplete((page, error) ->  {
		
        if(error == null)  {
			
            System.out.println (page);
				
            throw new IllegalArgumentException ("unexpected exception");
				
        
			} else  {
			
            error.printStackTrace(System.err);
				
        
			}
    
		});
		

	}


}