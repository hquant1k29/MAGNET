public class GPTCloneBench  {

 public String getName(String value)  {
	
    number = value.equals("") ? 0 : (value.length() > 4 ? Integer.parseInt(value.substring(value.length() - 4)) : Integer.parseInt(value));
		 
    number %= 1000;
		
    StringBuilder words = new StringBuilder();
		
    if (number >= 100)  {
		
        words.append(unitProcessor.getName(number / 100) + SEPARATOR + SCALE.getName(EXPONENT));
			
    
		}
    words.append((!tensProcessor.getName(number % 100).isEmpty() && number >= 100) ? SEPARATOR : "").append(tensProcessor.getName(number % 100));
		
    return words.toString();
		

	}


}