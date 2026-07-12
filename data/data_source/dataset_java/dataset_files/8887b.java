public class GPTCloneBench  {

public String getName(String inputValue)  {
	 
    StringBuilder text = new StringBuilder();
		
    int num = inputValue.length() > 3 ? Integer.parseInt(inputValue.substring(inputValue.length() - 3)) : Integer.parseInt(inputValue);
		
    boolean tensChecked = false;
		
    num %= 100;
		
    if(num >= 20)  {
		
	text.append(TOKENS[num / 10 - 2]);
			
	num %= 10;
			
	tensChecked = true;
			
    
		}
    num %= 20;
		
    if(num != 0)  {
		
	if (tensChecked) text.append(UNION_SEPARATOR);
			
	text.append(unitsProcessor.getName(num));
			
    
		}
    return text.toString();
		

	}


}