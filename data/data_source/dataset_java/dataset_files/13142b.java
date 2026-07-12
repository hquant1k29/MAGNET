public class GPTCloneBench  {

public String getName(String value)  {
	
    String temp = value.replace(".", SEPARATOR);
		
    String[] parts = temp.split(SEPARATOR);
		
    boolean isNegative = parts[0].contains("-");
		
    
    if(isNegative)  {
		
        parts[0] = parts[0].replace("-", "");
			
    
		}    for(int i = 0;
		 i < parts.length;
		 i++)  {
		
        parts[i] = processor.getName(parts[i]);
			
    
		}    return (isNegative ? MINUS + SEPARATOR : "") + String.join(SEPARATOR, parts);
		

	}


}