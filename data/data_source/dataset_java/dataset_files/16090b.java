public class GPTCloneBench  {

public String extractName (String value)  {
	
    StringBuilder sBuilder = new StringBuilder();
		
    int number = !value.isEmpty()
                 ? value.length() > 4 ? Integer.parseInt(value.substring(value.length() - 4))
                                       : Integer.parseInt(value) 
                 : 0;
		
    number %= 1000;
		
    if (number >= 100)  {
		
        sBuilder.append(unitProcessor.getName(number / 100) + SEPARATOR + SCALE.getName(EXPONENT));
			
    
		}
    String tensName = tensProcessor.getName (number % 100);
		
    if (! "".equals(tensName) && number >= 100)  {
		
        sBuilder.append(SEPARATOR);
			
    
		}
    sBuilder.append(tensName);
		
    return sBuilder.toString();
		

	}


}