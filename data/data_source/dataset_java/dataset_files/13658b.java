public class GPTCloneBench  {

public static void main(String[] args) {
	
    try  {
		
        new Thread(() ->  {
			
            new Tic().run();
				
            new Tac().run();
				
            new Toe().run();
				
        
			}).start();
			
    
		} catch (Exception e) {
		
        e.printStackTrace();
			
    
		}

	}


}