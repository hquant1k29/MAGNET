public class GPTCloneBench  {

public static void main(String[] args)  {
	
    try  {
		
        Thread t1 = new Thread(new Tic());
			
        Thread t2 = new Thread(new Tac());
			
        Thread t3 = new Thread(new Toe());
			
        t1.start();
			 
        t1.join();
			
        t2.start();
			 
        t2.join();
			
        t3.start();
			 
        t3.join();
			
    
		} catch (InterruptedException e)  {
		
        e.printStackTrace();
			
    
		}

	}


}