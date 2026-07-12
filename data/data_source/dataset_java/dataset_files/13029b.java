public class GPTCloneBench  {

class MyThread extends Thread  {
	
    private int times;
		
    private AtomicBoolean flag;
		    MyThread(int times, AtomicBoolean flag)  {
		
        this.times = times;
			
        this.flag = flag;
			
    
		}    public void run()  {
		
        for (int i = 0;
			 i < times;
			 i++)  {
			
            while (!flag.get())  {
				
            
				}
            System.out.println("World");
				
            flag.set(false);
				
        
			}
    
		}

	}


}