public class GPTCloneBench  {

public String getName (String value)  {
	
    String[] parts = value.split("\\.");
		
    String prefix = value.startsWith("-") ? MINUS.concat(SEPARATOR) : "";
		
    String name = (value.startsWith("-") ? prefix : "") + processor.getName (parts[0].replace("-", ""));
		
    name = name.equals(prefix) ? ZERO_TOKEN : name;
		
    // if there are decimals
    if (parts.length > 1)  {
		
         name = name.concat(SEPARATOR).concat(UNION_AND).concat(SEPARATOR).concat(processor.getName(parts[1])).concat(SEPARATOR).concat(SCALE.getName(-parts[1].length()));
			
    
		}
    return name;
		

	}


}