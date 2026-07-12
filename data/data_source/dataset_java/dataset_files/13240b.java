public class GPTCloneBench  {

   public String getName(String value)  {
	
    int number = StringUtils.isEmpty(value) ? 0 
                 : value.length() > 4 
                 ? Integer.parseInt(value.substring(value.length() - 4)) 
                 : Integer.parseInt(value);
		
                
    if (number < 100)  {
		
        return tensProcessor.getName(number % 100);
			
    
		}
    
    StringBuilder buffer = new StringBuilder(unitProcessor.getName(number / 100))
                            .append(SEPARATOR)
                            .append(SCALE.getName(EXPONENT));
		
    
    String tensName = tensProcessor.getName(number % 100);
		
    
    if (!tensName.isEmpty())  {
		
        buffer.append(SEPARATOR).append(tensName);
			
    
		}
    return buffer.toString();
		

	}


}