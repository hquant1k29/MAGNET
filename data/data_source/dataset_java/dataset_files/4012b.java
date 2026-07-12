public class GPTCloneBench  {

 public String getName (String value)  {
	
    StringBuilder buffer = new StringBuilder();
		
    int number;
		
    if (value.length() > 3)  {
		
        number = Integer.parseInt(value.substring(value.length() - 3), 10);
			
    
		} else  {
		
        number = Integer.parseInt(value, 10);
			
    
		}
    boolean fiftyFound = false;
		
    number %= 50;
		
    if (number >= 10)  {
		
        buffer.append(TOKENS[(number / 10) - 2]);
			
        number %= 10;
			
        fiftyFound = true;
			
    
		}
    if (number % 10 > 0)  {
		
        if (fiftyFound)  {
			
            buffer.append(UNION_SEPARATOR);
				
        
			}
        buffer.append(unitProcessor.getName(number));
			
    
		}
    return buffer.toString();
		

	}


}