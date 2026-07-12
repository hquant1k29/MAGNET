public class GPTCloneBench  {

 public String getName(String value)  {
	
    int number = "".equals(value) ? 0 : (value.length() > 4 ? Integer.parseInt(value.substring(value.length() - 4)) : Integer.parseInt(value));
		
    number %= 1000;
		
    StringBuilder sBuffer = new StringBuilder();
		
    if (number >= 100)  {
		
        sBuffer.append(unitProcessor.getName(number / 100)).append(SEPARATOR).append(SCALE.getName(EXPONENT));
			
    
		}
    if (!"".equals(tensProcessor.getName(number % 100)) && (number >= 100))  {
		
        sBuffer.append(SEPARATOR);
			
    
		}
    sBuffer.append(tensProcessor.getName(number % 100));
		
    return sBuffer.toString();
		

	}


}