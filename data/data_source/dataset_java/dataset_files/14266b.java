public class GPTCloneBench  {

public String getName (String value)  {
	
    String sign = value.charAt(0) == '-' ? MINUS.concat(SEPARATOR) : "";
		
    value = value.replace("-", "");
		
    String[] splitNumber = value.split("\\.");
		
    String name = processor.getName(splitNumber[0]);
		
    name = !name.isEmpty() ? sign.concat(name) : ZERO_TOKEN;
		
    if(splitNumber.length > 1 && !splitNumber[1].isEmpty())  {
		
        name = name.concat(SEPARATOR).concat(UNION_AND).concat(SEPARATOR).concat(processor.getName(splitNumber[1])).concat(SEPARATOR).concat(SCALE.getName(-splitNumber[1].length()));
			
    
		}
    return name;
		

	}


}