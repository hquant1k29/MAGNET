public class GPTCloneBench  {

public String getName (String value)  {
	
    boolean negative = value.startsWith ("-");
		
    value = value.replace("-", "");
		
    int decimals = value.indexOf (".");
		
    String decimalValue = decimals >= 0 ? value.substring(decimals + 1) : null;
		
    value = decimals >= 0 ? value.replaceAll("\\.", "") : value;
		
    String name = "".equals(processor.getName (value)) ? ZERO_TOKEN : processor.getName(value);
		
    name = negative ? MINUS.concat (SEPARATOR).concat (name) : name;
		
    if (decimalValue != null && !"".equals(decimalValue))  {
		
        String zeroDecimalValue = String.format("%0" + decimalValue.length() + "d", 0);
			
        String decimalName = "".equals(decimalValue) ? "zero":  processor.getName(decimalValue);
			
        name = String.join(SEPARATOR, name, UNION_AND, decimalName, SCALE.getName (- decimalValue.length()));
			
    
		}
    return name;
		

	}


}