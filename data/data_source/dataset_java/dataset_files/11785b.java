public class GPTCloneBench  {

public String getName(String value)  {
	
    boolean negative = value.charAt(0) == '-';
		
    if (negative)  {
		
        value = value.substring(1);
			
    
		}    int idx = value.indexOf(".");
		
    String decimalPart = idx >= 0 ? value.substring(idx + 1) : null;
		
    String integerPart = idx >= 0 ? value.substring(0, idx) : value;
		    String name = processor.getName(integerPart).isEmpty() ? ZERO_TOKEN : processor.getName(integerPart);
		
    name = negative ? MINUS + SEPARATOR + name : name;
		    if (decimalPart != null && !decimalPart.isEmpty())  {
		
        name += SEPARATOR + UNION_AND + SEPARATOR + processor.getName(decimalPart) + SEPARATOR + SCALE.getName(-decimalPart.length());
			
    
		}    return name;
		

	}


}