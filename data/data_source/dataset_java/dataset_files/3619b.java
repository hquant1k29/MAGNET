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
			
    
		}    int mod = number % 100;
		    if (mod < 10)  {
		
        offset = (mod % 10) - 1;
			
    
		} else if (mod < 20)  {
		
        offset = (mod % 20) - 1;
			
    
		}    if (offset != NO_VALUE && offset < TOKENS.length)  {
		
        buffer.append (TOKENS [offset]);
			
    
		}
    return buffer.toString ();
		

	}


}