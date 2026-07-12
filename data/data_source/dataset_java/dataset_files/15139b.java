public class MyThread extends Thread  {

    private AtomicBoolean flag;
	
    private int times;
	    MyThread(int times, AtomicBoolean flag)  {
	
        this.times = times;
		
        this.flag = flag;
		
    
	}    public void run() {
	
        for (int i = 0;
		 i < times;
		 i++)  {
		
            while (!flag.get())  {
			
            
			}
            System.out.println("Moon");
			
            flag.set(false);
			
        
		}
    
	}

}
