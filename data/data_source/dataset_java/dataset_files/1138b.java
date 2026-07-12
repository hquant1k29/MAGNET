public class GPTCloneBench  {

 public String getName (String value)  {
	
    StringBuilder buffer = new StringBuilder ();
		
    int offset = NO_VALUE;
		    int numberd;
		
    int lengthOfValue = value.length();
		
    if (lengthOfValue > 3)  {
		
        numberd = Integer.valueOf (value.substring (lengthOfValue - 3), 10);
			
    
		} else  {
		
        numberd = Integer.valueOf (value, 10);
			
    
		}    int getModValue = numberd % 100;
		    if (getModValue < 10)  {
		
        offset = (getModValue % 10) - 1;
			
    
		} else if (getModValue < 20)  {
		
        offset = (getModValue % 20) - 1;
			
    
		}    if (offset != NO_VALUE && offset < TOKENS.length)  {
		
        buffer.append (TOKENS [offset]);
			
    
		}
    return buffer.toString ();
		

	}


}