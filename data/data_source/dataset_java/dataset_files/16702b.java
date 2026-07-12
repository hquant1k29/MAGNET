public class GPTCloneBench  {

public String getName(String value)  {
	
    String[] array = value.split("-");
		
    String decimal = array[1];
		
    decimal = decimal.replaceAll("0", "");
		    if(!decimal.isEmpty())  {
		
        return processor.getName(array[0]) + SEPARATOR + processor.getName(decimal);
			
    
		} else  {
		
        return processor.getName(array[0]);
			
    
		}

	}


}