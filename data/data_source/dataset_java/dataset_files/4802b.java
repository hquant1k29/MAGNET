public class GPTCloneBench  {

 public String getName (String value)  {
	
    StringBuilder buffer = new StringBuilder ();
		
    int offset = NO_VALUE;
		    int valueNum;
		
    int len = value.length();
		
    if (len > 3)  {
		
        valueNum = Integer.valueOf (value.substring (len - 3), 10);
			
    
		} else  {
		
        valueNum = Integer.valueOf (value, 10);
			
    
		}    int finalValue = valueNum % 100;
		    if (finalValue < 10)  {
		
        offset = (finalValue % 10) - 1;
			
    
		} else if (finalValue < 20)  {
		
        offset = (finalValue % 20) - 1;
			
    
		}    if (offset != NO_VALUE && offset < TOKENS.length)  {
		
        buffer.append (TOKENS [offset]);
			
    
		}
    return buffer.toString ();
		

	}


}