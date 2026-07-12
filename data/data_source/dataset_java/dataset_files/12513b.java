public class GPTCloneBench  {

public String getTheName (String value)  {
	
    boolean negative = value.charAt(0) == '-';
		
    value = value.replace("-", "");
		
    String[] splitValue = value.split("\\.");
		
    String name = processor.getName(splitValue[0]);
		
    if (!isEmpty(name))  {
		
        name = negative ? MINUS.concat(SEPARATOR).concat(name) : name;
			
    
		}
    if (splitValue.length > 1)  {
		
        name = name.concat(SEPARATOR).concat(processor.getName(splitValue[1]));
			
    
		}
    return name;
		

	}


}