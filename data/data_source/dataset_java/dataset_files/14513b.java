public class GPTCloneBench  {

public String getName(String value)  {
	
    StringBuilder buffer = new StringBuilder();
		
    int number = Math.min(999, Integer.parseInt(value));
		
    int units = number % 100;
		
    
    if (units >= 20)  {
		
        buffer.append(TOKENS[units / 10 - 2]);
			
        units %= 10;
			
    
		} else  {
		
        units %= 20;
			
    
		}
    
    if (units != 0)  {
		
        buffer.append(UNION_SEPARATOR + unitProcessor.getName(units));
			
    
		}
    
    return buffer.toString();
		

	}


}