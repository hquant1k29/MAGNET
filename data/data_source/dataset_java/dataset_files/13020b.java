public class GPTCloneBench  {

 public String getName (String value)  {
	
    int number;
		
    if (value.length () > 3)  {
		
        number = Integer.parseInt (value.substring (value.length () - 3), 10);
			
    
		} else  {
		
        number = Integer.parseInt (value, 10);
			
    
		}
    int tens = (number / 10) - 2;
		
    int units = number % 10;
		
    StringBuilder buffer = new StringBuilder();
		 
 
    if (tens > 0)  {
		
        buffer.append(TOKENS [tens]);
			
    
		}
    if (units > 0 && tens > 0)  {
		
        buffer.append(UNION_SEPARATOR);
			
    
		}
    if (units > 0)  {
		
        buffer.append(unitProcessor.getName (units));
			
    
		}
    return buffer.toString();
		

	}


}