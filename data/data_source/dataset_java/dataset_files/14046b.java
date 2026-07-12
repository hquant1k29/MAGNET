public class GPTCloneBench  {

 public String getName(String value)  {
	
    String name = value.startsWith("-") ? MINUS.concat(SEPARATOR).concat(processor.getName(value.substring(1))) : processor.getName(value);
		
    
    if(value.indexOf(".") >= 0)  {
		
        String[] parts = value.split("\\.");
			
        parts[1] = !parts[1].isEmpty() ? processor.getName(parts[1]).concat(SEPARATOR).concat(SCALE.getName(-parts[1].length())) : ZERO_TOKEN;
			
        name += SEPARATOR.concat(UNION_AND).concat(SEPARATOR).concat(parts[1]);
			
    
		}
    return name;
		

	}


}