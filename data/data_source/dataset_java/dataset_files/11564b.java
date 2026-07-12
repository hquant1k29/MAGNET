public class GPTCloneBench  {

public String getName (String value)  {
	
    String result = "";
		
    int number;
		
    if (value.length () > 3)  {
		
        number = parseInt (value.substring (value.length () - 3));
			
    
		} else  {
		
        number = parseInt (value);
			
    
		}
    number %= 100;
		
    int offset = (number < 20) ? number - 1 : NO_VALUE;
		
    if (offset != NO_VALUE && offset < TOKENS.length)  {
		
        result = TOKENS[offset];
			
    
		}
    return result;
		

	}


}