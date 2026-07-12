public class GPTCloneBench  {

public String getName (String value)  {
	
    boolean negative = value.startsWith ("-");
		
    value = negative ? value.substring (1) : value;
		
    String decimalValue = (value.contains(".")) ? value.substring (value.indexOf (".") + 1) : null;
		
    value = decimalValue != null ? value.substring (0, value.indexOf (".")) : value;
		
    String name = processor.getName (value);
		
    name = name.isEmpty () ? ZERO_TOKEN : (negative ? MINUS.concat (SEPARATOR).concat (name) : name);
		
    return decimalValue != null && !decimalValue.isEmpty () ? name.concat (SEPARATOR).concat (UNION_AND).concat (SEPARATOR).concat (processor.getName (decimalValue)).concat (SEPARATOR).concat (SCALE.getName (- decimalValue.length ())) : name;
		

	}


}