public class GPTCloneBench  {

public String getName(String inpValue)  {
	
    boolean tensCheck = false;
		
    StringBuilder sb = new StringBuilder();
		
    int number = inpValue.length() > 3 ? Integer.parseInt(inpValue.substring(inpValue.length() - 3)) : Integer.parseInt(inpValue);
		
    number %= 100;
		
    if(number >= 20)  {
		
	sb.append(TOKENS[number / 10 - 2]);
			
	number %= 10;
			
	tensCheck = true;
			
    
		} else  {
		
	number %= 20;
			
    
		}
    if(number != 0)  {
		
	if (tensCheck) sb.append(UNION_SEPARATOR);
			
	sb.append(unitsProcessor.getName(number));
			
    
		}
    return sb.toString();
		

	}


}