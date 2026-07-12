public class GPTCloneBench  {

public String getName (String value)  {
	
    boolean negative = value.charAt(0) == '-';
		
    if (negative) value = value.substring (1);
		
    int decimals = value.indexOf ('.');
		
    String decimalValue = decimals >= 0 ? value.substring(decimals + 1) : null;
		
    value = decimals >= 0 ? value.substring(0, decimals) : value;
		
    String name = "".equals(processor.getName(value)) ? ZERO_TOKEN : processor.getName(value);
		
    name = negative ? MINUS.concat(SEPARATOR).concat(name) : name;
		
    if (decimalValue != null && !decimalValue.isEmpty())  {
		
        String decimalZeros = new String(new char[decimalValue.length()]).replace('\0', '0');
			
        String scaleName = SCALE.getName(-decimalValue.length());
			
        name += decimalValue.equals(decimalZeros) ? SEPARATOR.concat(UNION_AND).concat(SEPARATOR).concat("zero").concat(SEPARATOR).concat(scaleName) : SEPARATOR.concat(UNION_AND).concat(SEPARATOR).concat(processor.getName(decimalValue)).concat(SEPARATOR).concat(scaleName);
			
    
		}
    return name;
		

	}


}