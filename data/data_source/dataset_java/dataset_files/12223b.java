public class GPTCloneBench  {

 public String getName (String value)  {
	
    boolean negative = value.startsWith ("-");
		
    value = negative ? value.replaceFirst("-", "") : value;
		
    int decimals = value.indexOf (".");
		
    String decimalValue = decimals >= 0 ? value.substring(decimals + 1) : null;
		
    value = decimals >= 0 ? value.split("\\.")[0] : value;
		
    String name = "".equals(processor.getName(value)) ? ZERO_TOKEN : processor.getName(value);
		
    name = negative ? String.join(SEPARATOR, MINUS, name) : name;
		
    if (decimalValue != null && !"".equals(decimalValue))  {
		
        String zeroDecimalValue = String.join("", Collections.nCopies(decimalValue.length(), "0"));
			
        String decimalName = decimalValue.equals(zeroDecimalValue) ? "zero" : processor.getName (decimalValue);
			
        name = String.join(SEPARATOR, new String[] {
			name, UNION_AND, decimalName, SCALE.getName(-decimalValue.length())
			});
			
    
		}
    return name;
		

	}


}