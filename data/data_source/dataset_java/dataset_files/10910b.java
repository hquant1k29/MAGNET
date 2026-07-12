public class GPTCloneBench  {

 
public String getName(String value)  {
	
    int number = Integer.parseInt(value.substring(Math.max(0, value.length() - 3)));
		
    int units = number % 100;
		
    String response = "";
		
    
    if(units >= 20)  {
		
        int tens = units / 10 - 2;
			
        response += TOKENS[tens];
			
        units %= 10;
			
    
		}
    else  {
		
        units %= 20;
			
    
		}
    
    if(units != 0)  {
		
        response += UNION_SEPARATOR + unitProcessor.getName(units);
			
    
		}
    
    return response;
		

	}


}