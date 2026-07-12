public class GPTCloneBench  {

 public void run()  {
	
    CyclicBarrier saidHello = new CyclicBarrier(2);
		
    while (saidHello.getNumberWaiting() != 1)  {
		
        System.out.println("Hello");
			
        saidHello.await();
			
    
		} 
    System.out.println("World!");
		

	}


}