public class GPTCloneBench  {

 public String getName (String value)  {
	
    boolean negative = false;
		
    String decimalValue = null;
		
    String name = "";
		
    
    if (value.startsWith ("-"))  {
		
        negative = true;
			
        value = value.substring (1);
			
    
		}
    int decimals = value.indexOf (".");
		
    if (decimals >= 0)  {
		
        decimalValue = value.substring (decimals + 1);
			
        value = value.substring (0, decimals);
			
    
		}
    name = processor.getName (value);
		
        
    if (negative)  {
		
        name = MINUS.concat(SEPARATOR).concat(name);
			
    
		}
    if (decimalValue != null && !decimalValue.equals(""))  {
		
        String zeroDecimalValue = "";
			
        for (int i = 0;
			 i < decimalValue.length ();
			 i ++)  {
			
            zeroDecimalValue = zeroDecimalValue + "0";
				
        
			}
            
        if (decimalValue.equals (zeroDecimalValue))  {
			
            name = name.concat (SEPARATOR).concat (UNION_AND).concat (SEPARATOR).concat ("zero").concat (SEPARATOR).concat (SCALE.getName (- decimalValue.length ()));
				
        
			} else  {
			
            name = name.concat (SEPARATOR).concat (UNION_AND).concat (SEPARATOR).concat (processor.getName (decimalValue)).concat (SEPARATOR).concat (SCALE.getName (- decimalValue.length ()));
				
        
			}
    
		}
    return name;
		

	}


}