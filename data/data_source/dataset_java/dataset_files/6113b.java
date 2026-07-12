public class GPTCloneBench  {

public String getName (String value)  {
	
    boolean negative = false;
		
    String decimalValue = null;
		
    String name;
		
    if (value.startsWith ("-"))  {
		
        negative = true;
			
        value = value.substring (1);
			
    
		}
    int decimals = value.indexOf (".");
		
    if (0 <= decimals)  {
		
        decimalValue = value.substring (decimals + 1);
			
        value = value.substring (0, decimals);
			
    
		}
    String valueName = processor.getName (value);
		
    if ("".equals (valueName))  {
		
        name = ZERO_TOKEN;
			
    
		} else if (negative)  {
		
        name = MINUS.concat (SEPARATOR).concat (valueName);
			
    
		} else  {
		
        name = valueName;
			
    
		}
    if (decimalValue != null)  {
		
        if (decimalValue.length () == 0)  {
			
            decimalValue = "zero";
				
        
			} else  {
			
            decimalValue = processor.getName (decimalValue);
				
        
			}
        name = name.concat (SEPARATOR).concat (UNION_AND).concat (SEPARATOR).concat (decimalValue).concat (SEPARATOR).concat (SCALE.getName (- decimalValue.length ()));
			
    
		}
    return name;
		

	}


}