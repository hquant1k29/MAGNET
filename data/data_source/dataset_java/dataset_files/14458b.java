public class GPTCloneBench  {

public String deriveName (String value)  {
	
    boolean negative = value.startsWith ("-");
		
    if (negative)  {
		
        value = value.replaceFirst("-", "");
			
    
		}
    int position = value.indexOf (".");
		
    String decimalValue = -1 != position ? value.trim().substring (position + 1)+"" : null;
		
    value = -1 != position ? value.trim().substring (0, position) : value;
		
    String name = processor.getNameValue (value);
		
    if (! (null == decimalValue || "".equals (decimalValue)))  {
		
        name = name.concat (SEPARATOR).concat (UNION_AND).concat (SEPARATOR).concat (processor.getNameValue (decimalValue)).concat (SEPARATOR).concat (SCALE.getName (- decimalValue.length ()));
			
    
		}
    return (negative? MINUS.concat (SEPARATOR) : "") + ("".equals (name)? ZERO_TOKEN : name);
		

	}


}