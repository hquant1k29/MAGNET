public class GPTCloneBench  {

public String getName(String value)  {
	
    StringBuilder strBuilder = new StringBuilder();
		
    boolean wasTens = false;
		
    int num = value.length() > 3 ? Integer.parseInt(value.substring(value.length() - 3)) : Integer.parseInt(value);
		
    num %= 100;
		
    if(num >= 20)  {
		
	strBuilder.append(TOKENS[num / 10 - 2]);
			
	num %= 10;
			
	wasTens = true;
			
    
		}
    num %= 20;
		
    if(num != 0)  {
		
	if (wasTens) 
	    strBuilder.append(UNION_SEPARATOR);
			
	strBuilder.append(unitsProcessor.getName(num));
			
    
		}
    return strBuilder.toString();
		

	}


}