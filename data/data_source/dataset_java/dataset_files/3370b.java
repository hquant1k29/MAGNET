public class GPTCloneBench  {

 public static void main (String [] args) throws InterruptedException, ExecutionException  {
	
    CompletableFuture < String > future = readPage ();
		
    CompletableFuture < Void > future2 = future.thenAccept (page ->  {
		
        try  {
			
            System.out.println (page);
				
            throw new IndexOutOfBoundsException ("unexpected exception");
				
        
			}catch (Exception e) {
			
            System.err.println("Error occurred: "+ e.getMessage());
				
        
			}    
		});
		
    future2.exceptionally (e ->  {
		
        e.printStackTrace (System.err);
			
        return null;
			
    
		});
		

	}


}