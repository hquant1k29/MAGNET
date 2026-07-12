public class GPTCloneBench  {

public String getName (String value)  {
	
    String sign = value.startsWith("-") ? MINUS.concat(SEPARATOR) : "";
		
    int decimals = value.indexOf(".");
		
    String decimalValue = decimals >= 0 ? value.substring(++decimals) : "";
		
    String integerPart = decimals >= 0 ? value.substring(0, decimals-1) : value;
		
    String name = processor.getName ((decimalValue.isEmpty()) ? integerPart : integerPart.concat(sign));
		
    return decimals >= 0 && !decimalValue.isEmpty() ? name.concat(SEPARATOR).concat(UNION_AND).concat(SEPARATOR).concat(processor.getName (decimalValue)).concat(SEPARATOR).concat(SCALE.getName(-decimalValue.length())) : name;
		

	}


}