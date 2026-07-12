public class GPTCloneBench  {

public String getName (String value)  {
	
    boolean negative = false;
		    if (value.startsWith ("-"))  {
		
        negative = true;
			
        value = value.substring (1);
			
    
		}    int decimals = value.indexOf (".");
		
    String decimalValue = (0 <= decimals) ? value.substring (decimals + 1) : null;
		
    value = (0 <= decimals) ? value.substring (0, decimals) : value;
		    String name = processor.getName (value);
		
    name = ("".equals (name)) ? ZERO_TOKEN : name;
		
    if (negative)  {
		
        name = MINUS.concat (SEPARATOR).concat (name);
			
    
		}
    
    if (decimalValue != null && !( "".equals (decimalValue) ))  {
		
        String zeroDecimalValue = "";
			
        for (int i = 0;
			 i < decimalValue.length ();
			 i ++)  {
			
            zeroDecimalValue = zeroDecimalValue.concat("0");
				
        
			}
        name += SEPARATOR + UNION_AND + SEPARATOR + (decimalValue.equals (zeroDecimalValue) ? "zero" : processor.getName (decimalValue)) + SEPARATOR + SCALE.getName (- decimalValue.length ());
			
    
		}    return name;
		

	}


}