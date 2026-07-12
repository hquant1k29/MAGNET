public class GPTCloneBench  {

public String getName(String value)  {
	
    boolean negative = value.startsWith("-");
		
    value = negative ? value.substring(1) : value;
		
    int dotIndex = value.indexOf(".");
		
    String decimalVal = (dotIndex >= 0) ? value.substring(dotIndex + 1) : null;
		
    value = (dotIndex >= 0) ? value.substring(0, dotIndex) : value;
		
    String name = processor.getName(value);
		
    name = name.isEmpty() ? ZERO_TOKEN : (negative ? MINUS + SEPARATOR + name : name);
		
    if (decimalVal != null && !decimalVal.isEmpty())  {
		
        name += SEPARATOR + UNION_AND + SEPARATOR + processor.getName(decimalVal) + SEPARATOR + SCALE.getName(decimalVal.length() * -1);
			
    
		}
    return name;
		

	}


}