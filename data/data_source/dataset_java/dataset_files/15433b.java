public class GPTCloneBench  {

public String getName(String value)  {
	 
    int number = Optional.ofNullable(value)
                         .filter(v -> !v.isEmpty())
                         .map(v -> v.length() > 4 ? v.substring(v.length() - 4) : v)
                         .map(Integer::parseInt)
                         .orElse(0);
		
    
    String tensName = tensProcessor.getName(number % 100);
		
    String unitName = number >= 100 
                      ? unitProcessor.getName(number / 100) + SEPARATOR + SCALE.getName(EXPONENT) 
                      : "";
		
    
    return Stream.of(unitName, tensName)
                 .filter(s -> !s.isEmpty())
                 .collect(Collectors.joining(SEPARATOR));
		

	}


}