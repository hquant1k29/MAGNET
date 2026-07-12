public class GPTCloneBench  {

public String getName(String value)  {
	
    boolean isNegative = value.startsWith("-");
		
    if(isNegative) value = value.substring(1);
		    List<String> parts = Arrays.asList(value.split("\\."));
		
    parts.set(0, processor.getName(parts.get(0)));
		    if(parts.size() > 1) parts.set(1, processor.getName(parts.get(1)));
		    String name = String.join(SEPARATOR, parts);
		
    
    if(isNegative) name = MINUS.concat(SEPARATOR).concat(name);
		
    
    return name;
		

	}


}