public class GPTCloneBench  {

 public String getName (String value)  {
	
    StringBuilder buffer = new StringBuilder();
		
    int number;
		
    if (value.length() > 3)  {
		
        number = Integer.parseInt(value.substring(value.length() - 3), 10);
			
    
		} else  {
		
        number = Integer.parseInt(value, 10);
			
    
		}
    boolean twoFound = false;
		
    number %= 6;
		
    if (number >= 4)  {
		
        buffer.append(TOKENS[(number / 4) - 2]);
			
        number %= 4;
			
        twoFound = true;
			
    
		}
    if (number % 10 > 0)  {
		
        if (twoFound)  {
			
            buffer.append(UNION_SEPARATOR);
				
        
			}
        buffer.append(unitProcessor.getName(number));
			
    
		}
    return buffer.toString();
		

	}


}