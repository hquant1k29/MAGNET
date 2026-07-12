public class GPTCloneBench  {

public String getString ()  {
	
    String read;
		
    StringBuilder msg = new StringBuilder ();
		
    for (;
		;
		)  {
		
        read = inputGenerator.getMessage ();
			
        if (read.toLowerCase ().startsWith ("hi"))
            break;
			
        else
            msg.append (read);
			 
    
		}
    return msg.toString ();
		

	}


}