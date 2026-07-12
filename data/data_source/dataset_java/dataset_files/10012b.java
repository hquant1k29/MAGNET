public class GPTCloneBench  {

public String getName(String value)  {
	
    boolean isNeg = value.startsWith("-");
		
    value = isNeg ? value.substring(1) : value;
		    int decimal = value.indexOf(".");
		
    String decimalVal = decimal >= 0 ? value.substring(decimal + 1) : null;
		
    value = decimal >= 0 ? value.substring(0, decimal) : value;
		    String name = processor.getName(value).isEmpty() ? ZERO_TOKEN : processor.getName(value);
		
    name = isNeg ? MINUS.concat(SEPARATOR).concat(name) : name;
		    if (decimalVal != null && !decimalVal.isEmpty())  {
		
        String zeros = IntStream.range(0, decimalVal.length()).mapToObj(i -> "0").collect(Collectors.joining(""));
			
        name += SEPARATOR + UNION_AND + SEPARATOR + (decimalVal.equals(zeros) ? "zero" : processor.getName(decimalVal)) + SEPARATOR + SCALE.getName(-decimalVal.length());
			
    
		}
    return name;
		

	}


}