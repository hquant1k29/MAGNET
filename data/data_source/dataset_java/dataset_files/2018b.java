public class GPTCloneBench  {

 public String getName (String value)  {
	
    StringBuilder buffer = new StringBuilder ();
		
    int offset = NO_VALUE;
		
    int n;
		
    n = Integer.valueOf (value, 10);
		
    n %= 100;
		
    if (n < 10)  {
		
        offset = (n % 10) - 1;
			
    
		} else if (n < 20)  {
		
        offset = (n % 20) - 1;
			
    
		}
    if (offset != NO_VALUE && offset < TOKENS.length)  {
		
        buffer.append (TOKENS [offset]);
			
    
		}
    return buffer.toString ();
		

	}


}