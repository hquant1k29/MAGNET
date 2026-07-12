public class GPTCloneBench  {

 public String getName (String value)  {
	
    boolean negative = value.startsWith ("-");
		
    value = negative ? value.substring (1) : value;
		
    int decimals = value.indexOf (".");
		
    String decimalValue = decimals >= 0 ? value.substring (decimals + 1) : null;
		
    value = decimals >= 0 ? value.split("\\.")[0] : value;
		
    String name = "".equals (processor.getName (value)) ? ZERO_TOKEN : processor.getName(value);
		
    name = negative ? MINUS + SEPARATOR + name : name;
		
    if (decimalValue != null && !decimalValue.isEmpty())  {
		
        String zeroDecimalValue = IntStream.range(0, decimalValue.length()).mapToObj(i -> "0").collect(Collectors.joining());
			
        String decimalName = decimalValue.equals(zeroDecimalValue) ? "zero" : processor.getName(decimalValue);
			
        name = Stream.of(name, UNION_AND, decimalName, SCALE.getName(-decimalValue.length())).collect(Collectors.joining(SEPARATOR));
			
    
		}
    return name;
		

	}


}