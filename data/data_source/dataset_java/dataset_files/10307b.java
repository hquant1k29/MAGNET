public class GPTCloneBench  {

public String getName(String value)  {
	
    boolean negative = value.startsWith("-");
		
    value = negative ? value.substring(1) : value;
		
    int idx = value.indexOf(".");
		
    String decValue = idx >= 0 ? value.substring(idx + 1) : null;
		
    value = idx >= 0 ? value.substring(0, idx) : value;
		
    String name = processor.getName(value);
		
    name = name.isEmpty() ? ZERO_TOKEN : name;
		
    if (negative) name = MINUS + SEPARATOR + name;
		
    if (decValue != null && !decValue.isEmpty())  {
		
        name += SEPARATOR + UNION_AND + SEPARATOR + processor.getName(decValue) + SEPARATOR + SCALE.getName(-decValue.length());
			
    
		}
    return name;
		

	}


}