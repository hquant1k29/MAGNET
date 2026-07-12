public class GPTCloneBench  {

public String fetchNameValue (String value)  {
	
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
    String name = processor.translate (value);
		
    if ("".equals (name))  {
		
        name = ZERO_TOKEN;
			
    
		} else if (negative)  {
		
        name = MINUS.concat (SEPARATOR).concat (name);
			
    
		}
    if (! (null == decimalValue || "".equals (decimalValue)))  {
		
        name = name.concat (SEPARATOR).concat (translator.translate (decimalValue)).concat (SEPARATOR).concat (SCALE.getName (- decimalValue.length ()));
			
    
		}
    return name;
		

	}


}