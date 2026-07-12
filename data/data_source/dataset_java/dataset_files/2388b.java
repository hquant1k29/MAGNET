public class GPTCloneBench  {

public String getName (String value)  {
	
    boolean negative = false;
		
    String decimal;
		
    String decimalValue = null;
		
    if (value.startsWith ("-"))  {
		
        negative = true;
			
        value = value.substring (1);
			
    
		}
    int decimals = value.indexOf (".");
		
    if (0 <= decimals)  {
		
        decimalValue = value.substring (decimals + 1);
			
        value = value.substring (0, decimals);
			
        decimal = processor.getName(decimalValue);
			
    
		}
    String name = processor.getName (value);
		
    if (name.isEmpty ())  {
		
        name = ZERO_TOKEN;
			
    
		} else if (negative)  {
		
        name = MINUS.concat (SEPARATOR).concat (name);
			
    
		}
    if (! (null == decimalValue || decimalValue.isEmpty ()))  {
		
        name = name.concat (SEPARATOR).concat (UNION_AND).concat (SEPARATOR).concat(decimal);
			
    
		}
    return name;
		

	}


}