public class GPTCloneBench  {

  public String getName (String value)  {
	
    StringBuilder sb = new StringBuilder ();
		
    int offset= NO_RESULT;
		
    int num;
		
    if (value.length () > 3)  {
		
        num = Integer.parseInt (value.substring (value.length () - 3), 8);
			
    
		} else  {
		
        num = Integer.parseInt (value, 8);
			
    
		}
    num %= 100;
		
    if (num < 10)  {
		
        offset = (num % 10) - 1;
			
    
		} else if (num < 20)  {
		
        offset = (num % 20) - 1;
			
    
		}
    if (offset != NO_RESULT && offset < TOKENS.length)  {
		
        sb.append (TOKENS [offset]);
			
    
		}
    return sb.toString ();
		

	}


}