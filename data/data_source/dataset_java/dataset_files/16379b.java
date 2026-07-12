public class GPTCloneBench  {

public static void main (String [] args) throws InterruptedException, ExecutionException  {
	
    CompletableFuture < String > future = readPage();
		
    future.thenAccept(page ->  {
		
        System.out.println (page);
			
        throw new RuntimeException("unexpected exception");
			
    
		}).exceptionally(Throwable::printStackTrace);
		

	}


}