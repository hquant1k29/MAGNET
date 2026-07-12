public class GPTCloneBench  {

public String getName (String value)  {
	
    boolean negative = value.startsWith ("-");
		
    value = negative ? value.substring (1) : value;
		    int decimalVal = value.indexOf (".");
		
    String decimalPart = decimalVal >= 0 ? value.substring (decimalVal + 1) : null;
		
    value = decimalVal >= 0 ? value.substring (0, decimalVal) : value;
		    String name = processor.getName (value).isEmpty() ? ZERO_TOKEN : processor.getName (value);
		
    name = negative ? MINUS + SEPARATOR + name : name;
		
    
    if (!(decimalPart == null || decimalPart.isEmpty()))  {
		
        String decimalValZero = "0".repeat(decimalPart.length());
			
        name += SEPARATOR + UNION_AND + SEPARATOR + (decimalPart.equals(decimalValZero) ? "zero" : processor.getName(decimalPart)) + SEPARATOR + SCALE.getName(-decimalPart.length());
			
    
		}
    
    return name;
		

	}


}