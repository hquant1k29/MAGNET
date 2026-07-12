public class GPTCloneBench  {

public String getName (String value)  {
	
    int number = parseLastThreeDigit(value);
		
    int offset = calcOffset(number);
		
    if (offset != NO_VALUE)  {
		
        try  {
			
            return TOKENS[offset];
				
        
			} catch (ArrayIndexOutOfBoundsException e)  {
			
            return "";
				
        
			}
    
		}
    return "";
		

	}


}