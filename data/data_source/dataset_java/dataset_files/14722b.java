public class GPTCloneBench  {

 public String getName (String value)  {
	
    boolean negative = value.startsWith ("-");
		
    value = negative ? value.substring(1) : value;
		
    int decimals = value.indexOf (".");
		
    String decimalValue = decimals >= 0 ? value.substring(decimals + 1) : null;
		
    value = decimals >= 0 ? value.substring(0, decimals) : value;
		
    String name = !processor.getName(value).isEmpty() ? processor.getName(value) : ZERO_TOKEN;
		
    name = negative ? MINUS.concat(SEPARATOR).concat(name) : name;
		
    if (decimalValue != null && !decimalValue.isEmpty())  {
		
        String zeroDecimalValue = new String(new char[decimalValue.length()]).replace("\0", "0");
			
        String decimalName = decimalValue.equals(zeroDecimalValue) ? "zero":  processor.getName(decimalValue);
			
        name = String.format("%s%s%s%s%s%s", name, SEPARATOR, UNION_AND, SEPARATOR, decimalName, SEPARATOR, SCALE.getName (- decimalValue.length()));
			
    
		}
    return name;
		

	}


}