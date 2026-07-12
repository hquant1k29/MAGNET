public class GPTCloneBench  {

public static void main (String [] args) throws InterruptedException, ExecutionException  {
	
    CompletableFuture < String > future = readPage();
		
    future.thenApply(page ->  {
		
        System.out.println (page);
			
        throw new CountdownException("unexpected exception");
			
    
		}).exceptionally(e ->  {
		
        e.printStackTrace (System.err);
			
        return null;
			
    
		});
		

	}


}