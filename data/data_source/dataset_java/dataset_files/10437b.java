public class GPTCloneBench  {

class MyThread extends Thread  {
	
    final AtomicBoolean flag;
		
    final int times;
		    public MyThread(int times, AtomicBoolean flag) {
		
        this.times = times;
			
        this.flag = flag;
			
    
		}    @Override
    public void run() {
		
        for (int i = 0;
			 i < times;
			 i++)  {
			
            while (!flag.get())  {
				
            
				}
            System.out.println("Planet");
				
            flag.set(false);
				
        
			}
    
		}

	}


}