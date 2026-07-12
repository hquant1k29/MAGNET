public class GPTCloneBench  {

public String getName (String value)  {
	
    boolean negative = false;
		
    if (value.startsWith ("-"))  {
		
        negative = true;
			
        value = value.substring (1);
			
    
		}
    int decimals = value.indexOf (".");
		
    String decimalValue = null;
		
    if (0 <= decimals)  {
		
        decimalValue = value.substring (decimals + 1);
			
        value = value.substring (0, decimals);
			
    
		}
    String name = processor.getName (value);
		
    if ("".equals (name))  {
		
        name = ZERO_TOKEN;
			
    
		} else if (negative)  {
		
        name = MINUS + name;
			
    
		}
    if (! (null == decimalValue || "".equals (decimalValue)))  {
		
        String zeroDecimalValue = "";
			
        for (int i = 0;
			
        i < decimalValue.length ();
			 i ++)  {
			
            zeroDecimalValue = zeroDecimalValue + "0";
				
        
			}
        if (decimalValue.equals (zeroDecimalValue))  {
			
            name = name + UNION_AND + "zero" + SCALE.getName (- decimalValue.length ());
				
        
			} else  {
			
            name = name + UNION_AND + processor.getName (decimalValue) + SCALE.getName (- decimalValue.length ());
				
        
			}
    
		}
    return name;
		

	}


}