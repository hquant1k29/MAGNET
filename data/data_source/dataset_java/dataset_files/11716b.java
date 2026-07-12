public class GPTCloneBench  {

public String getName(String value)  {
	
    boolean isNegative = value.startsWith("-");
		
    if (isNegative)  {
		
        value = value.substring(1);
			
    
		}
    int decimalIndex = value.indexOf(".");
		
    String decimalPortion = decimalIndex >= 0 ? value.substring(decimalIndex + 1) : null;
		
    value = decimalIndex >= 0 ? value.substring(0, decimalIndex) : value;
		
    String name = processor.getName(value);
		
    name = name.isEmpty() ? ZERO_TOKEN : (isNegative ? MINUS + SEPARATOR + name : name);
		
    if (decimalPortion != null && !decimalPortion.isEmpty())  {
		
        name += SEPARATOR + UNION_AND + SEPARATOR + processor.getName(decimalPortion) + SEPARATOR + SCALE.getName(-decimalPortion.length());
			
    
		}
    return name;
		

	}


}