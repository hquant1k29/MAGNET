public class GPTCloneBench  {

 public String getName (String value)  {
	
    StringBuilder buffer = new StringBuilder();
		
    int number;
		
    if (value.length() > 3)  {
		
        number = Integer.parseInt(value.substring(value.length() - 3), 10);
			
    
		} else  {
		
        number = Integer.parseInt(value, 10);
			
    
		}
    boolean hundredsFound = false;
		
    number %= 100;
		
    if (number >= 20)  {
		
        buffer.append(TOKENS[(number / 20) - 2]);
			
        number %= 20;
			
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