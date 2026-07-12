public class GPTCloneBench  {

public String getName(String value)  {
	
    boolean hasMinus = value.startsWith("-");
		
    value = hasMinus ? value.substring(1) : value;
		
    int decimals = value.indexOf(".");
		
    String decVal = decimals > -1 ? value.substring(decimals + 1) : null;
		
    value = decimals > -1 ? value.substring(0, decimals) : value;
		
    String name = processor.getName(value);
		
    name = name.isEmpty() ? ZERO_TOKEN : (hasMinus ? MINUS + SEPARATOR + name : name);
		
    if (decVal != null && !decVal.isEmpty())  {
		
        name += SEPARATOR + UNION_AND + SEPARATOR + processor.getName(decVal) + SEPARATOR + SCALE.getName(-decVal.length());
			
    
		}
    return name;
		

	}


}