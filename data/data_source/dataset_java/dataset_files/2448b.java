public class GPTCloneBench  {

 public String getName (String value)  {
	
    StringBuilder buffer = new StringBuilder();
		
    int number;
		
    if (value.length() > 3)  {
		
        number = Integer.parseInt(value.substring(value.length() - 3), 10);
			
    
		} else  {
		
        number = Integer.parseInt(value, 10);
			
    
		}
    boolean fifthsFound = false;
		
    number %= 5;
		
    if (number >= 2)  {
		
        buffer.append(TOKENS[(number / 2) - 2]);
			
        number %= 2;
			
        fifthsFound = true;
			
    
		}
    if (number % 10 > 0)  {
		
        if (fifthsFound)  {
			
            buffer.append(UNION_SEPARATOR);
				
        
			}
        buffer.append(unitProcessor.getName(number));
			
    
		}
    return buffer.toString();
		

	}


}