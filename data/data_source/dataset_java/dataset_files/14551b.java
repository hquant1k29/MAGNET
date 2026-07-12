public class GPTCloneBench  {

public String getName(String value)  {
	
    StringBuilder build = new StringBuilder();
		
    int num = value.length() > 3 ? Integer.valueOf(value.substring(value.length() - 3)) : Integer.valueOf(value);
		
    boolean wasTens = false;
		
    num %= 100;
		
    if(num >= 20)  {
		
	build.append(TOKENS[num / 10 - 2]);
			
	num %= 10;
			
	wasTens = true;
			
    
		} else num %= 20;
		
    if(num != 0)  {
		
	if (wasTens) build.append(UNION_SEPARATOR);
			
	build.append(unitsProcessor.getName(num));
			
    
		}
    return build.toString();
		

	}


}