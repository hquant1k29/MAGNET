public class GPTCloneBench  {

public String getName (String value)  {
	
    StringBuilder buffer = new StringBuilder ();
		
    int number;
		
    if (value == "")  {
		
        number = 0;
			
    
		} else if (value.length () > 4)  {
		
        String substring = value.substring (value.length () - 4);
			
        number = Integer.parseInt (substring, 10);
			
    
		} else  {
		
        number = Integer.parseInt (value, 10);
			
    
		}
    number = number % 1000;
		
    if (number >= 100)  {
		
        String name = unitProcessor.getName (number / 100);
			
        buffer.append (name);
			
        buffer.append (SEPARATOR);
			
        buffer.append (SCALE.getName (EXPONENT));
			
    
		}
    String result = tensProcessor.getName (number % 100);
		
    if (! "".equals (result) && number >= 100)  {
		
        buffer.append (SEPARATOR);
			
    
		}
    buffer.append (result);
		
    return buffer.toString ();
		

	}


}