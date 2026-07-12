public class GPTCloneBench  {

 public String getName (String value)  {
	
    StringBuilder buffer = new StringBuilder ();
		
    int offset = NO_VALUE;
		    int num;
		
    int theLength = value.length();
		
    if (theLength > 3)  {
		
        num = Integer.valueOf (value.substring (theLength - 3), 10);
			
    
		} else  {
		
        num = Integer.valueOf (value, 10);
			
    
		}    int newValue = num % 100;
		    if (newValue < 10)  {
		
        offset = (newValue % 10) - 1;
			
    
		} else if (newValue < 20)  {
		
        offset = (newValue % 20) - 1;
			
    
		}    if (offset != NO_VALUE && offset < TOKENS.length)  {
		
        buffer.append (TOKENS [offset]);
			
    
		}
    return buffer.toString ();
		

	}


}