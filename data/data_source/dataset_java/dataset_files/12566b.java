public class GPTCloneBench  {

 public String getName(String value)  {
	
    boolean isNegative = value.charAt(0) == '-';
		
    value = isNegative ? value.substring(1) : value;
		
    int decimalIndex = value.indexOf(".");
		
    String decimalValue = decimalIndex == -1 ? null : value.substring(decimalIndex + 1);
		
    String name = "".equals(processor.getName(value)) ? ZERO_TOKEN : processor.getName(value);
		
    name = isNegative? MINUS + SEPARATOR + name : name;
		
    if(decimalValue != null && !decimalValue.isEmpty())  {
		
        name += decimalValue.matches("0+") ? SEPARATOR + UNION_AND + SEPARATOR + "zero" + SEPARATOR + SCALE.getName(-decimalValue.length())
            : SEPARATOR + UNION_AND + SEPARATOR + processor.getName(decimalValue) + SEPARATOR + SCALE.getName(-decimalValue.length());
			
    
		}
    return name;
		

	}


}