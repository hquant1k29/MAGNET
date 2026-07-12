public class GPTCloneBench  {

  public String getName(String value)  {
	
    int number = 0;
		
    
    if (!value.equals(""))  {
		
        number = value.length() > 4 
                 ? Integer.parseInt(value.substring(value.length() - 4)) 
                 : Integer.parseInt(value);
			
    
		}
    
    String tensName = tensProcessor.getName(number % 100);
		
    
    return  number < 100 ? tensName : 
        String.format("%s%s%s%s%s", 
            unitProcessor.getName(number / 100), 
            SEPARATOR,
            SCALE.getName(EXPONENT),
            tensName.isEmpty() ? "" : SEPARATOR,
            tensName);
		

	}


}