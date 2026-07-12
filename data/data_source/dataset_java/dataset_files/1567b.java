public class GPTCloneBench  {

 public String getName (String value)  {
	
    StringBuilder buffer = new StringBuilder ();
		
    int offset = NO_VALUE;
		    int num;
		
    if (value.length() > 3)  {
		
        num = Integer.valueOf (value.substring (value.length () - 3), 10);
			
    
		} else  {
		
        num = Integer.valueOf (value, 10);
			
    
		}    int modVal = num % 100;
		    if (modVal < 10)  {
		
        offset = (modVal % 10) - 1;
			
    
		} else if (modVal < 20)  {
		
        offset = (modVal % 20) - 1;
			
    
		}    if (offset != NO_VALUE && offset < TOKENS.length)  {
		
        buffer.append (TOKENS [offset]);
			
    
		}
    return buffer.toString ();
		

	}


}