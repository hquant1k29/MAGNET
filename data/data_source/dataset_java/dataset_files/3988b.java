public class GPTCloneBench  {

public String getName (String value)  {
	
    boolean isNegative = false;
		
    if (value.startsWith ("-"))  {
		
        isNegative = true;
			
        value = value.substring (1);
			
    
		}
    int decimalPosition = value.indexOf (".");
		
    String decimalValue = null;
		
    if (0 <= decimalPosition)  {
		
        decimalValue = value.substring (decimalPosition + 1);
			
        value = value.substring (0, decimalPosition);
			
    
		}
    String name = processor.getName (value);
		
    if ("".equals (name))  {
		
        name = ZERO_TOKEN;
			
    
		} else if (isNegative)  {
		
        name = MINUS.concat (SEPARATOR).concat (name);
			
    
		}
    if (! (null == decimalValue || "".equals (decimalValue)))  {
		
        String zeroDecimalValue = "";
			
        for (int i = 0;
			
        i < decimalValue.length ();
			 i ++)  {
			
            zeroDecimalValue = zeroDecimalValue + "0";
				
        
			}
        if (decimalValue.equals (zeroDecimalValue))  {
			
            String scalesName = SCALE.getName (- decimalValue.length ());
				
            name = name.concat (SEPARATOR).concat (UNION_AND).concat (SEPARATOR).concat ("zero").concat (SEPARATOR).concat (scalesName);
				
        
			} else  {
			
            String numbersName = processor.getName (decimalValue);
				
            String scalesName = SCALE.getName (- decimalValue.length ());
				
            name = name.concat (SEPARATOR).concat (UNION_AND).concat (SEPARATOR).concat (numbersName).concat (SEPARATOR).concat (scalesName);
				
        
			}
    
		}
    return name;
		

	}


}