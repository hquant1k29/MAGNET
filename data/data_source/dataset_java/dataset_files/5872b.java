public class GPTCloneBench  {

public static void main (String [] args) throws InterruptedException  {
	
    Runnable r = new Runnable ()  {
		
        @Override
        public void run ()  {
			
            try  {
				
                Thread.sleep (5000L);
					
            
				} catch (InterruptedException e)  {
				
                e.printStackTrace ();
					
            
				}
        
			}
    
		};    Thread t = new Thread (r);
		
    System.out.println ("Starting Server!");
		
    t.start ();
		
    t.join ();
		
    System.out.println ("Server is done!");
		

	}


}