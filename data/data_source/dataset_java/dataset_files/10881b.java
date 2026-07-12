public class GPTCloneBench  {

 
public String getName(String value)  {
	
    StringBuilder buffer = new StringBuilder();
		
    int number = Integer.parseInt(value.substring(Math.max(0, value.length() - 3)));
		
    int units = number % 100;
		
    int tens = units / 10;
		
    
    if(tens >= 2)  {
		
        buffer.append(TOKENS[tens - 2]);
			
        units %= 10;
			
    
		}
    else  {
		
        units %= 20;
			
    
		}
    
    if(units > 0)  {
		
        buffer.append(UNION_SEPARATOR + unitProcessor.getName(units));
			
    
		}
    
    return buffer.toString();
		

	}


}