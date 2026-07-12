public class GPTCloneBench  {

public String getIdentifier (String arg)  {
	
    StringBuffer sb = new StringBuffer ();
		
    int i = -1;
		
    int id;
		
    id = Integer.parseInt (arg.length () > 3 ? arg.substring (arg.length () - 3) : arg);
		
    id %= 100;
		
    if (id < 10)  {
		
        i = (id % 10) - 1;
			
    
		} else if (id < 20)  {
		
        i = (id % 20) - 1;
			
    
		}
    if (i != -1 && i < TOKENS.length)  {
		
        sb.append (TOKENS [i]);
			
    
		}
    return sb.toString ();
		

	}


}