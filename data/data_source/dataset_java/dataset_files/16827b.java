public class GPTCloneBench  {

 
public String getName(String value)  {
	
    value = value.length() > 3 ? value.substring(value.length() - 3) : value;
		
    int number = Integer.parseInt(value);
		
    number = number % 100;
		
    
    if(number < 20)  {
		
        return unitProcessor.getName(number);
			
    
		}
    
    int tens = (number / 10) - 2;
		
    int units = number % 10;
		
    
    return TOKENS[tens] + (units != 0 ? UNION_SEPARATOR + unitProcessor.getName(units) : "");
		

	}


}