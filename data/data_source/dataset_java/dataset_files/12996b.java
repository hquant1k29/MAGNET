public class GPTCloneBench  {

public String getName(String value)  {
	
    int number;
		
    
    if (value != null)  {
		
        number = value.length() > 4 
                 ? Integer.parseInt(value.substring(value.length() - 4)) 
                 : "".equals(value) ? 0 : Integer.parseInt(value);
			
    
		} else  {
		
        number = 0;
			
    
		}    String tensName = tensProcessor.getName(number % 100);
		
    String unitsName = number >= 100 
                       ? unitProcessor.getName(number / 100) + SEPARATOR + SCALE.getName(EXPONENT) 
                       : "";
		
    
    if (!tensName.isEmpty() && !unitsName.isEmpty())  {
		
        unitsName += SEPARATOR;
			
    
		}    return unitsName + tensName;
		

	}


}