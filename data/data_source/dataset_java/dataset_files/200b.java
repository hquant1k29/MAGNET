public class GPTCloneBench  {

  public String getName (String value)  {
	
    StringBuilder sb = new StringBuilder ();
		
    int offset = NO_VALUE;
		
    int no;
		
    if (value.length () > 3)  {
		
        no = Integer.valueOf (value.substring (value.length () - 3), 16);
			
    
		} else  {
		
        no = Integer.valueOf (value, 16);
			
    
		}
    no %= 100;
		
    if (no < 10)  {
		
        offset = (no % 10) - 1;
			
    
		} else if (no < 20)  {
		
        offset = (no % 20) - 1;
			
    
		}
    if (offset != NO_VALUE && offset < TOKENS.length)  {
		
        sb.append (TOKENS [offset]);
			
    
		}
    return sb.toString ();
		

	}


}