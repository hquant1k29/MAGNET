public class GPTCloneBench  {

public String getName(String value)  {
	
    int number = "".equals(value) ? 0 
                 : value.length() > 4 
                 ? Integer.parseInt(value.substring(value.length() - 4)) 
                 : Integer.parseInt(value);
		
                 
    String tensName = tensProcessor.getName(number % 100);
		
    
    return number < 100 
           ? tensName 
           : unitProcessor.getName(number / 100) + SEPARATOR + SCALE.getName(EXPONENT) 
             + (!tensName.isEmpty() ? SEPARATOR : "") 
             + tensName;
		

	}


}