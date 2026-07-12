public class GPTCloneBench  {

public String getName (String value)  {
	
    boolean negative = value.charAt(0) == '-';
		
    if (negative) value = value.substring (1);
		
    int decimals = value.indexOf ('.');
		
    String decimalValue = decimals != -1 ? value.substring(decimals + 1) : null;
		
    String name = processor.getName (decimals != -1 ? value.substring (0, decimals) : value);
		
    name = name.isEmpty() ? ZERO_TOKEN : (negative ? MINUS.concat(SEPARATOR).concat(name) : name);
		
    if (decimalValue != null && !decimalValue.isEmpty())  {
		
        String zeroDecimalValue = "".padStart(decimalValue.length(), '0');
			
        name += SEPARATOR.concat(UNION_AND).concat(SEPARATOR).concat(decimalValue.equals(zeroDecimalValue) ? "zero".concat(SEPARATOR).concat(SCALE.getName(-decimalValue.length())) : processor.getName(decimalValue).concat(SEPARATOR).concat(SCALE.getName(-decimalValue.length())));
			
    
		}
    return name;
		

	}


}