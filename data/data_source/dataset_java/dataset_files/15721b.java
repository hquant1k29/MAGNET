public class GPTCloneBench  {

public String getName(String value)  {
	
    boolean negative = value.startsWith("-");
		
    if(negative) value = value.substring(1);
		    int decimals = value.indexOf(".");
		
    String decimalValue = decimals >= 0 ? value.substring(decimals + 1) : null;
		
    value = decimals >= 0 ? value.substring(0, decimals) : value;
		    String name = !processor.getName(value).isEmpty() ? processor.getName(value) : ZERO_TOKEN;
		
    if(negative) name = String.join(SEPARATOR, MINUS, name);
		    if(decimalValue != null && !decimalValue.isEmpty()) {
		
        String zeroDecimalValue = decimalValue.replaceAll(".","0");
			
        boolean isAllZero = decimalValue.equals(zeroDecimalValue);
			
        String suffix = isAllZero ? "zero" : processor.getName(decimalValue);
			
        name = String.join(SEPARATOR, name, UNION_AND, suffix, SCALE.getName(- decimalValue.length()));
			
    
		}    return name;
		

	}


}