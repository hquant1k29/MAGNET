public class GPTCloneBench  {

public String getName(String value)  {
	
    int number = "".equals(value) ? 0 
                 : value.length() > 4 
                 ? Integer.parseInt(value.substring(value.length() - 4)) 
                 : Integer.parseInt(value);
		
    
    String tensName = tensProcessor.getName(number % 100);
		
    String unitName = number >= 100 
                      ? unitProcessor.getName(number / 100) + SEPARATOR + SCALE.getName(EXPONENT) 
                      : "";
		
    
    return Stream.of(unitName, tensName)
                 .filter(s -> !s.isEmpty())
                 .collect(Collectors.joining(SEPARATOR));
		

	}


}