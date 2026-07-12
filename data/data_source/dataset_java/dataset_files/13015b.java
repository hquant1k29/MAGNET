public class GPTCloneBench  {

public String getName (String value)  {
	
    boolean negative = value.startsWith ("-");
		
    if (negative)  {
		
        value = value.substring (1);
			
    
		}
    int decimals = value.indexOf (".");
		
    String decimalValue = null;
		
    if (decimals >= 0)  {
		
        decimalValue = value.substring (decimals + 1);
			
        value = value.substring (0, decimals);
			
    
		}
    String name = "".equals (processor.getName (value)) ? ZERO_TOKEN : processor.getName (value);
		
    if (negative)  {
		
        name = MINUS.concat (SEPARATOR).concat (name);
			
    
		}
    if (decimalValue != null && ! "".equals (decimalValue))  {
		
        name += (decimalValue.equals (new String(new char[decimalValue.length()]).replace('\0', '0'))) 
            ? SEPARATOR + UNION_AND + SEPARATOR + "zero" + SEPARATOR + SCALE.getName(- decimalValue.length()) 
            : SEPARATOR + UNION_AND + SEPARATOR + processor.getName (decimalValue) + SEPARATOR + SCALE.getName(- decimalValue.length());
			
    
		}
    return name;
		

	}


}