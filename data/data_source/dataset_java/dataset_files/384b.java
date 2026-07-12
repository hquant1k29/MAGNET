public class GPTCloneBench  {

  public static void main (String [] args) throws InterruptedException  {
	
        Thread t4 = new Thread (() ->  {
		
            try  {
			
                Thread.sleep (5 * 1000);
				
            
			} catch (InterruptedException e)  {
			
                e.printStackTrace ();
				
            
			}
        
		});
		
        System.out.println ("Starting Server!");
		
        t4.start ();
		
        t4.join ();
		
        System.out.println ("Server is done!");
		

	}


}