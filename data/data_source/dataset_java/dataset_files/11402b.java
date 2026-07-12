public class GPTCloneBench  {

public String getName(String value)  {
	
    boolean negative = false;
		
    if (value.startsWith("-"))  {
		
        value = value.substring(1);
			
        negative = true;
			
    
		}
    
    int decimals = value.indexOf(".");
		
    String decimalValue = decimals >= 0 ? value.substring(decimals + 1) : null;
		
    value = decimals >= 0 ? value.substring(0, decimals) : value;
		
    
    String name = "".equals(processor.getName(value)) ? ZERO_TOKEN : processor.getName(value);
		
    if (negative) name = MINUS + SEPARATOR + name;
		
    
    if (decimalValue != null && !"".equals(decimalValue))  {
		
        String zeroString = new String(new char[decimalValue.length()]).replace("\0","0");
			
        boolean isAllZero = decimalValue.equals(zeroString);
			
        name += SEPARATOR + UNION_AND + SEPARATOR + (isAllZero ? "zero" : processor.getName(decimalValue)) + SEPARATOR + SCALE.getName(-decimalValue.length());
			
    
		}
    
    return name;
		

	}


}