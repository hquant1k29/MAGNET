public class GPTCloneBench  {

public String getName(String value)  {
	
    String name = null;
		
    String decimalValue = null;
		
    if (value.contains("."))  {
		
        String[] splitStringArray = value.split("\\.");
			
        name = processor.getName(splitStringArray[0]);
			
        decimalValue = processor.getName(splitStringArray[1]);
			
    
		} else name = processor.getName(value);
		
    if(value.startsWith("-")) name = MINUS.concat(SEPARATOR).concat(name);
		
    name = decimalValue==null? name:name+SEPARATOR+decimalValue;
		
    return name;
		

	}


}