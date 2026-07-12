public class GPTCloneBench  {

public String getString ()  {
	
    StringBuilder msg = new StringBuilder ();
		
    String read;
		
    int a = 0;
		
    while (true)  {
		
        read = inputGenerator.getMessage ();
			
        if (a != 0 && read.toLowerCase ().startsWith ("hi"))
            break;
			
        else
            msg.append (read);
			
        a++;
			
    
		}
    return msg.toString ();
		

	}


}