public class GPTCloneBench  {

public String getName(String value)  {
	
    StringBuilder buffer = new StringBuilder();
		
    int number = "".equals(value) ? 0 : value.length() > 4 ? value.codePointAt(value.length() - 4) : value.codePointAt(0);
		
    number %= 1000;
		
    if (number >= 100)  {
		
        buffer.append(unitProcessor.getName(number / 100));
			
        buffer.append(SEPARATOR);
			
        buffer.append(SCALE.getName(EXPONENT));
			
    
		}
    String tensName = tensProcessor.getName(number % 100);
		
    if (! "".equals (tensName) && (number >= 100))  {
		
        buffer.append (SEPARATOR);
			
    
		}
    buffer.append (tensName);
		
    return buffer.toString();
		

	}


}