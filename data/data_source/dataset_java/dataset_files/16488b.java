public class GPTCloneBench  {

public String getMoniker (String val)  {
	
    StringBuilder sBuilder = new StringBuilder ();
		
    int pos = NO_VALUE;
		
    int entry = Integer.parseInt(val.length () > 3? val.substring(val.length () - 3) : val);
		
    entry %= 100;
		
    pos = entry < 10? (entry % 10) - 1: (entry < 20? (entry % 20) - 1 : pos);
		
    if (pos != NO_VALUE && pos < TOKENS.length)  {
		
        sBuilder.append (TOKENS[pos]);
			
    
		}
    return sBuilder.toString ();
		

	}


}