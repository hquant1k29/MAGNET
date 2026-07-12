public class GPTCloneBench  {

public String getName(String value)  {
	
    boolean negative = value.startsWith("-");
		
    String decimalValue = null;
		
    
    if(negative) value = value.replaceFirst("-", "");
		
    
    int decimals = value.indexOf(".");
		
    
    if(decimals >= 0) {
		
        decimalValue = value.substring(decimals + 1);
			
        value = value.substring(0, decimals);
			
    
		}    String name = "".equals(processor.getName(value)) ? ZERO_TOKEN : processor.getName(value);
		
    name = negative ? MINUS.concat(SEPARATOR).concat(name) : name;
		
    
    if(decimalValue != null && !decimalValue.isEmpty()) {
		
        String zeroDecimalValue = new String(new char[decimalValue.length()]).replace('\0', '0');
			
        name += SEPARATOR + UNION_AND + SEPARATOR + (decimalValue.equals(zeroDecimalValue) ? "zero" : processor.getName(decimalValue)) + SEPARATOR + SCALE.getName(-decimalValue.length());
			
    
		}
    
    return name;
		

	}


}