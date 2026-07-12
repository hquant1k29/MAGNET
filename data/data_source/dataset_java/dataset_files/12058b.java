public class GPTCloneBench  {

public String getName(String val)  {
	
    int num = val.length() > 3 ? Integer.valueOf(val.substring(val.length() - 3)) : Integer.valueOf(val);
		
    StringBuilder strBuilder = new StringBuilder();
		
    num %= 100;
		
    boolean wasTens = true;
		
    if(num >= 20)  {
		
	strBuilder.append(TOKENS[num / 10 - 2]);
			
 	num %= 10;
			
 	wasTens = false;
			
    
		}
    num %= 20;
		
    if(num != 0)  {
		
	if (!wasTens) strBuilder.append(UNION_SEPARATOR);
			
	strBuilder.append(unitsProcessor.getName(num));
			
    
		}
    return strBuilder.toString();
		

	}


}