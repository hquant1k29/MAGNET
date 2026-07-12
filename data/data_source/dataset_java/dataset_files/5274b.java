public class GPTCloneBench  {

 public String getName (String value)  {
	
    StringBuilder buffer = new StringBuilder ();
		
    int offset = NO_VALUE;
		    int number;
		
    int length = value.length();
		
    if (length > 3)  {
		
        number = Integer.valueOf (value.substring (length - 3), 10);
			
    
		} else  {
		
        number = Integer.valueOf (value, 10);
			
    
		}    int remainderValue = number % 100;
		    if (remainderValue < 10)  {
		
        offset = (remainderValue % 10) - 1;
			
    
		} else if (remainderValue < 20)  {
		
        offset = (remainderValue % 20) - 1;
			
    
		}    if (offset != NO_VALUE && offset < TOKENS.length)  {
		
        buffer.append (TOKENS [offset]);
			
    
		}
    return buffer.toString ();
		

	}


}