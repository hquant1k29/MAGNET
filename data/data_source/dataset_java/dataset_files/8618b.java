public class GPTCloneBench  {

 public synchronized void run()  {
	
    int i = 2;
		
    while (i < 50)  {
		
        while (s.getState() != 1)  {
			
            s.wait();
				
        
			}
        System.out.println("t2 " + i);
			
        s.setState(2);
			
        i = i + 3;
			
        s.notifyAll();
			
    
		}

	}


}