public class GPTCloneBench  {

  public static void main (String [] args) throws InterruptedException  {
	
        Thread t3 = new Thread (() ->  {
		
            try  {
			
                Thread.sleep (5000);
				
            
			} catch (InterruptedException e)  {
			
                e.printStackTrace ();
				
            
			}
        
		});
		
        System.out.println ("Starting Server!");
		
        t3.start ();
		
        t3.join ();
		
        System.out.println ("Server is done!");
		

	}


}