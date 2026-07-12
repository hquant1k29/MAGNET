public class GPTCloneBench  {

public String getName (String value)  {
	
    String sign = value.startsWith("-") ? MINUS.concat(SEPARATOR) : "";
		
    String[] parts = value.contains(".") ? value.split("\\.") : new String[] {
		 value, "" 
		};
    String name = processor.getName(parts[0].replace("-", ""));
		
    if(!name.isEmpty()) name = sign.concat(name);
		
    else name = ZERO_TOKEN;
		
    if(!parts[1].isEmpty()) name.concat(SEPARATOR).concat(UNION_AND).concat(SEPARATOR).concat(processor.getName(parts[1])).concat(SEPARATOR).concat(SCALE.getName(-parts[1].length()));
		
    return name;
		

	}


}