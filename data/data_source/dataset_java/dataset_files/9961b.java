public class GPTCloneBench  {

 public String getName (String userInput)  {
	
    int decimalIndex = userInput.indexOf(".");
		
    String decimalValue = null;
		
    String name;
		
    boolean negative = userInput.startsWith(minus);
		    if (negative)  {
		
        userInput = userInput.substring(1);
			
    
		}    if (decimalIndex >= 0)  {
		
        decimalValue = userInput.substring(decimalIndex + 1);
			
        userInput = userInput.substring(0, decimalIndex);
			
    
		}    name = processor.getName(userInput);
		    if (name.equals(""))  {
		
        name = ZERO_TOKEN;
			
    
		}
    else if (negative)  {
		
        name = MINUS + SEPARATOR + name;
			
    
		}    if (decimalValue != null && !decimalValue.equals(""))  {
		
        String zeroDecimalValue = "";
			
        int decimalLength = decimalValue.length();
			
        for (int i = 0;
			 i < decimalLength;
			 i++)  {
			
            zeroDecimalValue = zeroDecimalValue + "0";
				
        
			}
        if (decimalValue.equals(zeroDecimalValue))  {
			
            name = name.concat (SEPARATOR).concat (UNION_AND).concat (SEPARATOR).concat ("zero").concat (SEPARATOR).concat (SCALE.getName (- decimalLength));
				
        
			}
        else  {
			
            name = name.concat (SEPARATOR).concat (UNION_AND).concat (SEPARATOR).concat (processor.getName (decimalValue)).concat (SEPARATOR).concat (SCALE.getName (- decimalLength));
				
        
			}
    
		}
    return name;
		

	}


}