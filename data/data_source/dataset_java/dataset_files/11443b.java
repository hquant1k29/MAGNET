public class GPTCloneBench  {

 public String getName (String value)  {
	
    boolean isNegative = value.charAt(0) == '-';
		
    value = isNegative ? value.substring(1) : value;
		
    int decimalPosition = value.indexOf(".");
		
    String decimalValue = decimalPosition == -1 ? null : value.substring(decimalPosition + 1);
		
    value = decimalPosition == -1 ? value : value.substring(0, decimalPosition);
		
    String name = processor.getName(value).isEmpty() ? ZERO_TOKEN : processor.getName(value);
		
    if(isNegative) name = MINUS + SEPARATOR + name;
		
    if(decimalValue != null && !"".equals(decimalValue))  {
		
        String zeroDecimalValue = String.join("", Collections.nCopies(decimalValue.length(), "0"));
			
        name += SEPARATOR + UNION_AND + SEPARATOR + (decimalValue.equals(zeroDecimalValue) ? "zero" : processor.getName(decimalValue)) + SEPARATOR + SCALE.getName(-decimalValue.length());
			
    
		}
    return name;
		

	}


}