public class GPTCloneBench  {

public String getName(String value)  {
	
    int number = Optional.ofNullable(value)
                         .map(v -> v.length() > 4 
                               ? v.substring(v.length() - 4) 
                               : v)
                         .filter(Pattern.compile("\\d+").asPredicate())
                         .map(Integer::parseInt)
                         .orElse(0);
		
                         
    String tensName = tensProcessor.getName(number % 100);
		
    String unitName = number >= 100 
                      ? unitProcessor.getName(number / 100) + SEPARATOR + SCALE.getName(EXPONENT) 
                      : "";
		
    
    return String.join(SEPARATOR, Arrays.asList(unitName, tensName));
		

	}


}