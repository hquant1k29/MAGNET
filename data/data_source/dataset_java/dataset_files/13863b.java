public class GPTCloneBench  {

public String getName(String value)  {
	
    boolean negative = value.startsWith("-");
		
    value = negative ? value.substring(1) : value;
		    int firstDecimal = value.indexOf(".");
		
    String decimalValue = null;
		    if (firstDecimal >= 0)  {
		
        decimalValue = value.substring(firstDecimal + 1);
			
        value = value.substring(0, firstDecimal);
			
    
		}    String name = processor.getName(value);
		
    name = name.isEmpty() ? ZERO_TOKEN : name;
		    if (negative)  {
		
        name = MINUS + SEPARATOR + name;
			
    
		}    if (decimalValue != null && decimalValue.length() > 0)  {
		
        name += SEPARATOR + UNION_AND + SEPARATOR + processor.getName(decimalValue) + SEPARATOR + SCALE.getName(-decimalValue.length());
			
    
		}    return name;
		

	}


}