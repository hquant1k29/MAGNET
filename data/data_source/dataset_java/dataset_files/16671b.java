public class GPTCloneBench  {

 public String getName (String value)  {
	
    boolean isNegative = false;
		
    if(value.startsWith("-"))  {
		
        isNegative = true;
			
        value = value.substring(1);
			
    
		}
    int decimalPos = value.indexOf(".");
		
    String decimalValue = decimalPos > -1 ? value.substring(decimalPos + 1) : null;
		
    value = decimalPos > -1 ? value.substring(0, decimalPos) : value;
		
    String name = processor.getName(value);
		
    name = "".equals(name) ? ZERO_TOKEN : (isNegative ? MINUS + SEPARATOR + name : name);
		
    if(decimalValue != null && !"".equals(decimalValue))  {
		
        String format = decimalValue.replaceAll("\\d", "0");
			
        name += SEPARATOR + UNION_AND + SEPARATOR + (decimalValue.equals(format) ? "zero" : processor.getName(decimalValue)) + SEPARATOR + SCALE.getName(-decimalValue.length());
			
    
		}
    return name;
		

	}


}