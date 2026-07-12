public class GPTCloneBench  {

public List<String> getString ()  {
	
    List<String> msg = new ArrayList<> ();
		
    String read;
		
    do  {
		
        read = inputGenerator.getMessage ();
			
        msg.add (read);
			
    
		} while (read.toLowerCase ().startsWith ("hi"));
		
    return msg;
		

	}


}