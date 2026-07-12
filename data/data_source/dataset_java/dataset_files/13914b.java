public class GPTCloneBench  {

 public String getName (String value)  {
	
    int number;
		
    if (value.length() > 3)  {
		
        number = Integer.parseInt(value.substring(value.length() - 3), 10);
			
    
		} else  {
		
        number = Integer.parseInt(value, 10);
			
    
		}    int tens = number / 10;
		
    int unit = number % 10;
		    StringBuilder buffer = new StringBuilder();
		
    if (tens > 1)  {
		
        buffer.append(TOKENS[tens - 2]);
			
        if (tens % 10 != 0 && unit > 0)  {
			
            buffer.append(UNION_SEPARATOR);
				
        
			}
    
		}
    if (unit > 0)  {
		
        buffer.append(unitProcessor.getName(unit));
			
    
		}
    return buffer.toString();
		

	}


}