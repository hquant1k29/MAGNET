public class GPTCloneBench  {

public String getName(String value)  {
	
    boolean negative = false;
		
    if (value.startsWith("-"))  {
		
        negative = true;
			
        value = value.substring(1);
			
    
		}
    int index = value.indexOf(".");
		
    String remainder = null;
		
    if (index > -1)  {
		
        remainder = value.substring(index + 1);
			
        value = value.substring(0, index);
			
    
		}
    String name = processor.getName(value);
		
    name = name.isEmpty() ? ZERO_TOKEN : (negative ? MINUS.concat(SEPARATOR).concat(name) : name);
		
    if (remainder != null && !remainder.isEmpty())  {
		
        name += SEPARATOR + UNION_AND + SEPARATOR + processor.getName(remainder) + SEPARATOR + SCALE.getName(-remainder.length());
			
    
		}
    return name;
		

	}


}