public class GPTCloneBench  {

public static void main (String [] args)  {
	
    int announceTimes = 5;
		
    AtomicBoolean announced = new AtomicBoolean (false);
		
    MyThread object = new MyThread (announceTimes, announced);
		
    object.start ();
		
    for (int i = 0;
		
    i < announceTimes;
		 i ++)  {
		
        while (announced.get ())  {
			
        
			}
        System.out.println ("Bonjour ");
			
        announced.set (true);
			
    
		}

	}


}