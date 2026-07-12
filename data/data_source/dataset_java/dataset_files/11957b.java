public class GPTCloneBench  {

public String getName (String value)  {
	
    String name = value.startsWith("-") ? MINUS.concat(SEPARATOR).concat(processor.getName(value.substring(1))) : processor.getName(value);
		
    if (!name.contains(".")) return name;
		
    String[] parts = name.split("\\.");
		
    return parts[1].isEmpty() ? ZERO_TOKEN : name.concat(SEPARATOR).concat(UNION_AND).concat(SEPARATOR).concat(processor.getName(parts[1])).concat(SEPARATOR).concat(SCALE.getName(-parts[1].length()));
		

	}


}