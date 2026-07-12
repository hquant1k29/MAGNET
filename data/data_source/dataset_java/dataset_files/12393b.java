public class GPTCloneBench  {

public static void main(String[] args) {
	
    Runnable[] taskList =  {
		new Tic(), new Tac(), new Toe()
		};
    for(Runnable task : taskList) {
		
        new Thread(task).start();
			
        while(Thread.activeCount() > 1) {
			
            Thread.yield();
				
        
			}
    
		}

	}


}