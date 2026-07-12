public class GPTCloneBench  {

public String getName(String value)  {
	
    StringBuilder buildStr = new StringBuilder();
		
    int numbers = value.length() > 3 ? Integer.valueOf(value.substring(value.length() - 3)) : Integer.valueOf(value);
		
    boolean tensPresent = false;
		
    numbers %= 100;
		
    if(numbers >= 20)  {
		
	buildStr.append(TOKENS[numbers / 10 - 2]);
			
	numbers %= 10;
			
	tensPresent = true;
			
    
		} else numbers %= 20;
		
    if(numbers != 0)  {
		
	if (tensPresent) buildStr.append(UNION_SEPARATOR);
			
	buildStr.append(unitsProcessor.getName(numbers));
			
    
		}
    return buildStr.toString();
		

	}


}