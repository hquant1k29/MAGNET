public class GPTCloneBench  {

 public String getName (String value)  {
	
    StringBuilder buffer = new StringBuilder ();
		
    int offset = NO_VALUE;
		    int num;
		
    int length = value.length();
		
    if (length > 3)  {
		
        num = Integer.valueOf (value.substring (length - 3), 10);
			
    
		} else  {
		
        num = Integer.valueOf (value, 10);
			
    
		}    int remainVal = num % 100;
		    if (remainVal < 10)  {
		
        offset = (remainVal % 10) - 1;
			
    
		} else if (remainVal < 20)  {
		
        offset = (remainVal % 20) - 1;
			
    
		}    if (offset != NO_VALUE && offset < TOKENS.length)  {
		
        buffer.append (TOKENS [offset]);
			
    
		}
    return buffer.toString ();
		

	}


}