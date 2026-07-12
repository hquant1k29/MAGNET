public class GPTCloneBench  {

public static void main(String[] args) {
	
    try {
		
        Tic tic = new Tic();
			
        Tac tac = new Tac();
			
        Toe toe = new Toe();
			
        tic.run();
			
        if(!Thread.currentThread().isInterrupted()) {
			
            tac.run();
				
        
			}
        if(!Thread.currentThread().isInterrupted()) {
			
            toe.run();
				
        
			}
    
		} catch (RuntimeException e) {
		
        e.printStackTrace();
			
    
		}

	}


}