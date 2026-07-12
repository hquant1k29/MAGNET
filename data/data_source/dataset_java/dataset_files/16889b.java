public class GPTCloneBench  {

public String getName(String value)  {
	
    boolean minus = false;
		
    if(value.charAt(0) == '-')  {
		
        minus = true;
			
        value = value.replace("-", "");
			
    
		}
    String[] parts = value.split("\\.");
		
    String name = processor.getName(parts[0]);
		
    name = StringUtils.defaultIfEmpty(name, ZERO_TOKEN);
		
    name = minus? MINUS + SEPARATOR + name: name;
		
    if (parts.length > 1)  {
		
        String decimal = processor.getName(parts[1]);
			
        name += SEPARATOR + UNION_AND + SEPARATOR + decimal + SEPARATOR + SCALE.getName(-parts[1].length());
			
    
		}
    return name;
		

	}


}