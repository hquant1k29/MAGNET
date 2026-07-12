public class GPTCloneBench  {

public static void main(String[] args)  {
	
    try  {
		
        Tic tic = new Tic();
			
        tic.run();
			
        Tac tac = new Tac();
			
        tac.run();
			
        Toe toe = new Toe();
			
        toe.run();
			
    
		} catch (Exception e)  {
		
        e.printStackTrace();
			
    
		}

	}


}