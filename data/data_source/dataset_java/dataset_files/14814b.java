public class GPTCloneBench  {

 public String getName(String value)  {
	
    int valueLength = value.length();
		
    number = "".equals(value) ? 0 : (valueLength > 4 ? Integer.parseInt(value.substring(valueLength - 4)) : Integer.parseInt(value));
		
    StringBuilder words = new StringBuilder();
		
    if (number >= 100)  {
		
        words.append(unitProcessor.getName(number / 100)).append(SEPARATOR).append(SCALE.getName(EXPONENT));
			
    
		}
    if (!tensProcessor.getName(number % 100).isEmpty() && (number >= 100))  {
		
        words.append(SEPARATOR);
			
    
		}
    words.append(tensProcessor.getName(number % 100));
		
    return words.toString();
		

	}


}