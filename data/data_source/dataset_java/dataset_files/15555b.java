public class GPTCloneBench  {

public String getName(String value)  {
	
    boolean negative = value.startsWith("-");
		
    value = negative ? value.substring(1) : value;
		    int decimals = value.indexOf(".");
		
    String decimalValue = decimals >= 0 ? value.substring(decimals + 1) : null;
		
    value = decimals >= 0 ? value.substring(0, decimals) : value;
		    String name = "".equals(processor.getName(value)) ? ZERO_TOKEN : processor.getName(value);
		
    name = negative ? MINUS + SEPARATOR + name : name;
		    if (decimalValue != null && !decimalValue.isEmpty())  {
		
        String zeroDecimalValue = "0".repeat(decimalValue.length());
			
        String suffix = decimalValue.equals(zeroDecimalValue) ? "zero" : processor.getName(decimalValue);
			
        name = name + SEPARATOR + UNION_AND + SEPARATOR + suffix + SEPARATOR + SCALE.getName(-decimalValue.length());
			
    
		}    return name;
		

	}


}