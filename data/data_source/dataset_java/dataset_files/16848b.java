public class GPTCloneBench  {

 public String getName(String value)  {
	
    boolean isNegative = false;
		
    if(value.startsWith("-"))  {
		
        isNegative = true;
			
        value = value.substring(1);
			
    
		}
    String[] parts = value.split("\\.");
		
    String decimalValue;
		
    if (parts.length > 1)  {
		
        decimalValue = parts[1];
			
        value = parts[0];
			
    
		} else decimalValue = null;
		
    String name = processor.getName(value);
		
    name = "".equals(name) ? ZERO_TOKEN : name;
		
    if(isNegative) name = MINUS + SEPARATOR + name;
		
    if(decimalValue != null && !decimalValue.isEmpty())  {
		
        String zeroDecimalValue = String.join("", Collections.nCopies(decimalValue.length(), "0"));
			
        name += decimalValue.equals(zeroDecimalValue) ? SEPARATOR + UNION_AND + SEPARATOR + "zero" + SEPARATOR + SCALE.getName(-decimalValue.length())
            : SEPARATOR + UNION_AND + SEPARATOR + processor.getName(decimalValue) + SEPARATOR + SCALE.getName(-decimalValue.length());
			
    
		}
    return name;
		

	}


}