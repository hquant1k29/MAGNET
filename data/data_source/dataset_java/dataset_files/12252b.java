public class GPTCloneBench  {

public String getName(String value)  {
	
    StringBuilder buffer = new StringBuilder ();
		
    int number = (value == null || value.length() == 0) ? 0 : (value.length () > 4) ? Integer.parseInt(value.substring (value.length () - 4)) : Integer.parseInt(value);
		
    number %= 1000;
		
    if (number >= 100)  {
		
        buffer.append (unitProcessor.getName (number / 100)).append (SEPARATOR).append (SCALE.getName (EXPONENT));
			
    
		}
    buffer.append((number >= 100) ? SEPARATOR : "").append(tensProcessor.getName (number % 100));
		
    return buffer.toString();
		

	}


}