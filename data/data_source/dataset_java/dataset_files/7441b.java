public class GPTCloneBench  {

 public String getName (String value)  {
	
    boolean negative = false;
		
    if (value.startsWith ("-"))  {
		
        negative = true;
			
        value = value.substring (1);
			
    
		}
    int index = value.indexOf (".");
		
    String decimalNumber = null;
		
    if (0 <= index)  {
		
        decimalNumber = value.substring (index + 1);
			
        value = value.substring (0, index);
			
    
		}
    String name = processor.getName (value);
		
    if (name.equals (""))
        name = ZERO_TOKEN;
		
    else if (negative)
        name = MINUS.concat (SEPARATOR) + name;
		
    if (decimalNumber != null && !(decimalNumber.equals ("")))  {
		
        String zeroDecimalValue = "";
			
        for (int i = 0;
			 i < decimalNumber.length ();
			 i++)  {
			
            zeroDecimalValue = zeroDecimalValue + "0";
				
        
			}
        if (decimalNumber.equals (zeroDecimalValue))
            name = name.concat (SEPARATOR).concat (UNION_AND).concat (SEPARATOR).concat ("zero").concat (SEPARATOR).concat (SCALE.getName (-decimalNumber.length ()));
			
        else
            name = name.concat (SEPARATOR).concat (UNION_AND).concat (SEPARATOR).concat (processor.getName (decimalNumber)).concat (SEPARATOR).concat (SCALE.getName (-decimalNumber.length ()));
			
    
		}
    return name;
		

	}


}