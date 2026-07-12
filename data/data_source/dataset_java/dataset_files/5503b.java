public class GPTCloneBench  {

public void getString ()  {
	
    StringBuilder msg = new StringBuilder ();
		
    String read;
		
    do  {
		
        read = inputGenerator.getMessage ();
			
        msg.append (read);
			
    
		} while (!read.toLowerCase ().startsWith ("bye"));
		

	}


}