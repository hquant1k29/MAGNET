public class GPTCloneBench  {

 public String getName (String value)  {
	
    StringBuilder buffer = new StringBuilder();
		
    boolean hundredsFound = false;
		
    int number;
		
    if (value.length() > 3)  {
		
        number = Integer.parseInt(value.substring(value.length() - 3), 10);
			
    
		} else  {
		
        number = Integer.parseInt(value, 10);
			
    
		}
    number %= 1000;
		
    if (number >= 100)  {
		
        buffer.append(TOKENS[(number / 100) - 2]);
			
        number %= 100;
			
        hundredsFound = true;
			
    
		}
    if (number % 10 > 0)  {
		
        if (hundredsFound)  {
			
            buffer.append(UNION_SEPARATOR);
				
        
			}
        buffer.append(unitProcessor.getName(number));
			
    
		}
    return buffer.toString();
		

	}


}