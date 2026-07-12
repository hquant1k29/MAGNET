public class GPTCloneBench  {

public String getValName (String value)  {
	
    boolean negative = false;
		
    if (value.startsWith ("-"))  {
		
        negative = true;
			
        value = value.substring (1);
			
    
		}
    int dotPosition = value.indexOf (".");
		
    String decimalPart = null;
		
    if (0 <= dotPosition)  {
		
        decimalPart = value.substring (dotPosition + 1);
			
        value = value.substring (0, dotPosition);
			
    
		}
    String name = processor.transformToName (value);
		
    if ("".equals (name))  {
		
        name = ZERO_TOKEN;
			
    
		} else if (negative)  {
		
        name = MINUS.concat (SEPARATOR).concat (name);
			
    
		}
    if (! (null == decimalPart || "".equals (decimalPart)))  {
		
        name = name.concat (SEPARATOR).concat (UNION_AND).concat (SEPARATOR).concat (processor.transformToName(decimalPart)).concat (SEPARATOR).concat (SCALE.transformToName(- decimalPart.length ()));
			
    
		}
    return name;
		

	}


}