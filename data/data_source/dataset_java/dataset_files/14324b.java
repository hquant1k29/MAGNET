public class GPTCloneBench  {

public String getName(String value)  {
	
    boolean negative = false;
		
    if (value.charAt(0) == '-')  {
		
        negative = true;
			
        value = value.substring(1);
			
    
		}
    int decimals = value.indexOf(".");
		
    String decimalSection = decimals != -1 ? value.substring(decimals + 1) : null;
		
    value = decimals != -1 ? value.substring(0, decimals) : value;
		
    String name = processor.getName(value);
		
    name = name.isEmpty() ? ZERO_TOKEN : (negative ? MINUS + SEPARATOR : "") + name;
		
    if (decimalSection != null && decimalSection.length() != 0)  {
		
        name += SEPARATOR + UNION_AND + SEPARATOR + processor.getName(decimalSection) + SEPARATOR + SCALE.getName(-decimalSection.length());
			
    
		}    return name;
		

	}


}