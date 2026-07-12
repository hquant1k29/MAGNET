public class GPTCloneBench  {

public String getName(String value)  {
	
    boolean negative = value.charAt(0) == '-';
		
    
    if(negative) value = value.substring(1);
		
    
    String decimalValue = null;
		
    int decimals = value.indexOf(".");
		
    
    if(decimals >= 0) {
		
        decimalValue = value.substring(decimals + 1);
			
        value = value.substring(0, decimals);
			
    
		}    String name = processor.getName(value);
		
    name = name.isEmpty() ? ZERO_TOKEN : name;
		
    
    if(negative) name = MINUS + SEPARATOR + name;
		
    
    if(decimalValue != null && !decimalValue.isEmpty()) {
		
        String zeroDecimalValue = decimalValue.replaceAll(".","0");
			
        name += SEPARATOR + UNION_AND + SEPARATOR + (decimalValue.equals(zeroDecimalValue) ? "zero" : processor.getName(decimalValue)) + SEPARATOR + SCALE.getName(-decimalValue.length());
			
    
		}
    
    return name;
		

	}


}