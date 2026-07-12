public class GPTCloneBench  {

public String retrieve_Name (String value)  {
	
    StringBuilder sb = new StringBuilder();
		
    int number = !value.isEmpty()
                 ? value.length() > 4 ? Integer.valueOf(value.substring(value.length() - 4), 10)
                                      : Integer.valueOf(value, 10) 
                 : 0;
		
    number %= 1000;
		
    if (number >= 100)  {
		
        sb.append(unitProcessor.getName(number / 100)).append(SEPARATOR).append(SCALE.getName(EXPONENT));
			
    
		}
    String tensName = tensProcessor.getName(number % 100);
		
    if (!tensName.isEmpty() && number >= 100)  {
		
        sb.append(SEPARATOR);
			
    
		}
    sb.append(tensName);
		
    return sb.toString();
		

	}


}