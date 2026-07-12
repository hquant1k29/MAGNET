public class GPTCloneBench  {

 
public String getName(String value)  {
	
    int number = value.length() > 3 ? Integer.parseInt(value.substring(value.length() - 3)) : Integer.parseInt(value);
		
    int units = number % 100;
		
    String response = "";
		
    
    if(units >= 20)  {
		
        response += TOKENS[(number / 10) - 2];
			
        units %= 10;
			
    
		}
    
    if(units > 0)  {
		
        response += UNION_SEPARATOR + unitProcessor.getName(units);
			
    
		}
    
    return response;
		

	}


}