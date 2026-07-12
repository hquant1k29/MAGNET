public class GPTCloneBench  {

public String getName(String value)  {
	
    if(value.contains("."))  {
		
        String[] split = value.split("\\.");
			
        return processor.getName(split[0]) + SEPARATOR + processor.getName(split[1]);
			
    
		} else  {
		
        return processor.getName(value.replaceAll("-", ""));
			
    
		}

	}


}