public class GPTCloneBench  {

public String retrieveName (String value)  {
	
    StringBuffer buffer = new StringBuffer ();
		
    int number = value.length() > 4 
                 ? Integer.valueOf(value.substring(value.length() - 4), 10) 
                 : value.isEmpty()
                   ? 0 
                   : Integer.valueOf(value, 10);
		
    number %= 1000;
		
    if (number >= 100)  {
		
        buffer.append(unitProcessor.getName(number / 100)).append(SEPARATOR).append(SCALE.getName(EXPONENT));
			
    
		}
    String tensName = tensProcessor.getName(number % 100);
		
    if (!tensName.isEmpty() && number >= 100)  {
		
        buffer.append(SEPARATOR);
			
    
		}
    buffer.append(tensName);
		
    return buffer.toString();
		

	}


}