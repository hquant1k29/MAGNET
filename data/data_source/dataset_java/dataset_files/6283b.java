public class GPTCloneBench  {

 public String getName (String value)  {
	
    boolean isNegative = false;
		
    if (value.startsWith ("-"))  {
		
        isNegative = true;
			
        value = value.substring (1);
			
    
		}
    int decimalPointPosition = value.indexOf (".");
		
    String decimalValue = null;
		
    if (decimalPointPosition >= 0)  {
		
        decimalValue = value.substring (decimalPointPosition + 1);
			
        value = value.substring (0, decimalPointPosition);
			
    
		}
    String name = processor.getName (value);
		
    if (name.equals (""))
        name = ZERO_TOKEN;
		
    else if (isNegative)
        name = MINUS.concat (SEPARATOR).concat (name);
		
    if (decimalValue != null && !decimalValue.equals (""))  {
		
        String zeroDecimalValue = "";
			
        for (int i = 0;
			 i < decimalValue.length ();
			 i++)  {
			
            zeroDecimalValue += "0";
				
        
			}
        if (decimalValue.equals (zeroDecimalValue))
            name = name.concat (SEPARATOR).concat (UNION_AND).concat (SEPARATOR).concat ("zero").concat (SEPARATOR).concat (SCALE.getName (-decimalValue.length ()));
			
        else
            name = name.concat (SEPARATOR).concat (UNION_AND).concat (SEPARATOR).concat (processor.getName (decimalValue)).concat (SEPARATOR).concat (SCALE.getName (-decimalValue.length ()));
			
    
		}    return name;
		

	}


}