public class GPTCloneBench  {

 
public String getName(String value)  {
	
    int number = Integer.parseInt(value);
		
    number = number % 100;
		
    
    if(number < 20)  {
		
        return number != 0 ? unitProcessor.getName(number) : "";
			
    
		}
    else  {
		
        String response = TOKENS[(number / 10) - 2];
			
        number %= 10;
			
        
        if(number != 0)  {
			
            response.join(UNION_SEPARATOR, unitProcessor.getName(number));
				
        
			}
        
        return response;
			
    
		}

	}


}