public class GPTCloneBench  {

public String getName(String value)  {
	
    int number = Pattern.matches("\\d+", value) 
                 ? value.length() > 4 
                 ? Integer.parseInt(value.substring(value.length() - 4)) 
                 : Integer.parseInt(value) 
                 : 0;
		
                 
    String tensName = tensProcessor.getName(number % 100);
		
    String unitName = number >= 100 
                      ? unitProcessor.getName(number / 100) + SEPARATOR + SCALE.getName(EXPONENT) 
                      : "";
		
    
    return new StringJoiner(SEPARATOR)
            .add(unitName)
            .add(tensName)
            .toString();
		

	}


}