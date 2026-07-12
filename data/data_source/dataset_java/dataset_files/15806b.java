public class GPTCloneBench  {

public String getName (String value)  {
	
    boolean negative = false;
		
    if (value.startsWith ("-"))  {
		
        negative = true;
			
        value = value.substring (1);
			
    
		}
    int decimals = value.indexOf (".");
		
    String decimalValue = decimals >= 0 ? value.substring (decimals + 1) : null;
		
    value = decimals >= 0 ? value.substring (0, decimals) : value;
		
    String name = "".equals (processor.getName (value)) ? ZERO_TOKEN : processor.getName (value);
		
    if (negative)  {
		
        name = MINUS + SEPARATOR + name;
			
    
		}
    if (decimalValue != null && !"".equals (decimalValue))  {
		
        String zeroDecimalValue = new String(new char[decimalValue.length ()]).replace("\0", "0");
			
        if (decimalValue.equals (zeroDecimalValue))  {
			
            name = name.concat (SEPARATOR).concat (UNION_AND).concat (SEPARATOR).concat ("zero").concat (SEPARATOR).concat (SCALE.getName(- decimalValue.length()));
				
        
			} else  {
			
            name = name.concat (SEPARATOR).concat (UNION_AND).concat (SEPARATOR).concat (processor.getName (decimalValue)).concat (SEPARATOR).concat (SCALE.getName(- decimalValue.length()));
				
        
			}
    
		}
    return name;
		

	}


}