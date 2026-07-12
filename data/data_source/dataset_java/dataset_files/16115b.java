public class GPTCloneBench  {

public String getName (String value)  {
	
    boolean negative = value.charAt(0) == '-';
		
    if (negative) value = value.substring(1);
		
    String[] parts = value.split("\\.");
		
    String name = processor.getName (parts[0]);
		
    name = name.isEmpty() ? ZERO_TOKEN : MINUS.concat(SEPARATOR).concat(name);
		
    if (parts.length > 1 && !parts[1].isEmpty())  {
		
        name = name.concat (SEPARATOR).concat(UNION_AND).concat(SEPARATOR).concat(processor.getName (parts[1])).concat (SEPARATOR).concat(SCALE.getName(-parts[1].length()));
			
    
		}
    return name;
		

	}


}