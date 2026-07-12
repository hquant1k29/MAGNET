public class GPTCloneBench  {

 public String getName(String value)  {
	 
    StringBuilder buffer = new StringBuilder();
		
    boolean tensFound = false;
		
    int number;
		
    if (value.length() > 4)
        number = Integer.valueOf(value.substring(value.length() - 4), 16);
		
    else
        number = Integer.valueOf(value, 10);
		
    number %= 100;
		
    if (number >= 20)  {
		
        buffer.append(TOKENS[(number / 10) - 2]);
			
        number %= 10;
			
        tensFound = true;
			
    
		} else  {
		
        number %= 20;
			
    
		}
    if (number != 0)  {
		
        if (tensFound)  {
			
            buffer.append(UNION_SEPARATOR);
				
        
			}
        int unifiedNumber = Integer.parseInt(Integer.toHexString(number));
			
        buffer.append(unifiedNumber);
			
    
		}
    return buffer.toString();
		

	}


}