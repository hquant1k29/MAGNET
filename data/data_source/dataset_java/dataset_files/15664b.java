public class GPTCloneBench  {

 public String getName(String value) {
	
    boolean isNegative = value.startsWith("-");
		
    String[] parts = value.split("\\.",2);
		
    String name = processor.getName(isNegative ? parts[0].substring(1) : parts[0]);
		
    if(name.isEmpty())
        name = ZERO_TOKEN;
		
    if(isNegative)
        name = MINUS.concat(SEPARATOR).concat(name);
		
    if(parts.length>1 && !parts[1].isEmpty()) {
		
        String decimalName = processor.getName(parts[1]);
			
        if(!"0".equals(decimalName))
            name.concat(SEPARATOR).concat(UNION_AND).concat(SEPARATOR).concat(decimalName).concat(SEPARATOR).concat(SCALE.getName(-parts[1].length()));
			
    
		}
    return name;
		

	}


}