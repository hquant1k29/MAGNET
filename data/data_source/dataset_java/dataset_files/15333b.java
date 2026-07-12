public class GPTCloneBench  {

 public String getName(String value)  {
	
    boolean isNegative = value.charAt(0) == '-';
		
    value = isNegative ? value.substring(1) : value;
		
    int decimalPoint = value.indexOf(".");
		
    String decimalValue = decimalPoint != -1 ? value.substring(decimalPoint + 1) : null;
		
    String name = processor.getName(value.split("\\.")[0]);
		
    name = "".equals(name) ? ZERO_TOKEN : name;
		
    name = isNegative ? MINUS.concat(SEPARATOR).concat(name) : name;
		
    if(decimalValue != null && !decimalValue.isEmpty())  {
		
        String zeroValue = decimalValue.replaceAll("[1-9]", "0");
			
        name += SEPARATOR + UNION_AND + SEPARATOR + (decimalValue.equals(zeroValue) ? "zero" : processor.getName(decimalValue)) + SEPARATOR + SCALE.getName(-decimalValue.length());
			
    
		}
    return name;
		

	}


}