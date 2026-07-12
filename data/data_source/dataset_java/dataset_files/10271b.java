public class GPTCloneBench  {

 public String getName(String value)  {
	
    number = "".equals(value) ? 0 : (value.length() > 4 ? Integer.parseInt(value.substring(value.length() - 4)) : Integer.parseInt(value));
		
    number %= 1000;
		
    String output = "";
		
    if (number >= 100)  {
		
        output = String.format("%s%s%s", unitProcessor.getName(number / 100), SEPARATOR, SCALE.getName(EXPONENT));
			
    
		}
    if (!"".equals(tensProcessor.getName(number % 100)) && (number >= 100))  {
		
        output += SEPARATOR;
			
    
		}
    output = output + tensProcessor.getName(number % 100);
		
    return output;
		

	}


}