public class GPTCloneBench  {

 public void run()  {
	
    boolean saidHello = false;
		
    for (int i = 0;
		 i < sayThisManyTimes;
		 i++)  {
		
        while (! saidHello)  {
			
            System.out.println("Hello");
				
            saidHello = true;
				
        
			} 
        System.out.println("World!");
			
        saidHello = false;
			
    
		}

	}


}