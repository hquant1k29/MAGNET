public class GPTCloneBench  {

 
public String getName(String value)  {
	
    StringBuilder buffer = new StringBuilder();
		
    boolean tensFound = false;
		
    value = value.length() > 3 ? value.substring(value.length() - 3) : value;
		
    int number = Integer.parseInt(value);
		
    number %= 100;
		
    if (number >= 20)  {
		
        buffer.append(TOKENS[(number / 10) - 2]);
			
        tensFound = true;
			
        number %= 10;
			
    
		} else  {
		
        number = number % 20;
			
    
		}
    if (number != 0)  {
		
        if (tensFound)  {
			
            buffer.append(UNION_SEPARATOR);
				
        
			}
        buffer.append(unitProcessor.getName(number));
			
    
		}
    return buffer.toString();
		

	}


}