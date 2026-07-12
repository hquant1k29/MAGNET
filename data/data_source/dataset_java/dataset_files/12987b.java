public class GPTCloneBench  {

public String getName(String value)  {
	
    String name = "";
		
    int number = Integer.valueOf(value.length() > 3 ? value.substring(value.length() - 3) : value);
		
    number %= 100;
		
    if(number >= 20)  {
		
	name += TOKENS[number / 10 - 2];
			
	number %= 10;
			
    
		} else  {
		
	number %= 20;
			
    
		}
    if(number != 0)  {
		
	if (!name.isEmpty()) name += UNION_SEPARATOR;
			
	name += unitProcessor.getName(number);
			
    
		}
    return name;
		

	}


}