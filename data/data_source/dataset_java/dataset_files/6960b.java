public class GPTCloneBench  {

public String getHandle (String value)  {
	
    StringBuilder sb = new StringBuilder ();
		
    int off = NO_VALUE;
		
    int digit = Integer.parseInt (value.length () > 3 ? value.substring (value.length () - 3) : value);
		
    digit %= 100;
		
    if (digit < 10)  {
		
        off = (digit % 10) - 1;
			
    
		} else if (digit < 20)  {
		
        off = (digit % 20) - 1;
			
    
		}
    if (off != NO_VALUE && off < TOKENS.length)  {
		
        sb.append (TOKENS[off]);
			
    
		}
    return sb.toString ();
		

	}


}