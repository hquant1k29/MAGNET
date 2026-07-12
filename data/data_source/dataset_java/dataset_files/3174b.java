public class GPTCloneBench  {

 public String getName (String value)  {
	
    StringBuilder buffer = new StringBuilder();
		
    int number;
		
    if (value.length() > 3)  {
		
        number = Integer.parseInt(value.substring(value.length() - 3), 10);
			
    
		} else  {
		
        number = Integer.parseInt(value, 10);
			
    
		}
    boolean tenFound = false;
		
    number %= 10;
		
    if (number >= 6)  {
		
        buffer.append(TOKENS[(number / 6) - 2]);
			
        number %= 6;
			
        tenFound = true;
			
    
		}
    if (number != 0)  {
		
        if (tenFound)  {
			
            buffer.append(UNION_SEPARATOR);
				
        
			}
        buffer.append(unitProcessor.getName(number));
			
    
		}
    return buffer.toString();
		

	}


}