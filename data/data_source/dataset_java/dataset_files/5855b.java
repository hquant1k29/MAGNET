public class GPTCloneBench  {

public String getName (String value)  {
	
    StringBuilder buffer = new StringBuilder ();
		
    int number;
		
    if (value.equals (""))  {
		
        number = 0;
			
    
		} else  {
		
        number = Integer.valueOf (value.substring (value.length () - 4), 10);
			
    
		}
    if (number >= 100)  {
		
        buffer.append (unitProcessor.getName (number / 100));
			
        buffer.append (SEPARATOR);
			
        buffer.append (SCALE.getName (EXPONENT));
			
        buffer.append (SEPARATOR);
			
        String tensName = tensProcessor.getName (number % 100);
			
        if (! "".equals (tensName))  {
			
            buffer.append (tensName);
				
        
			}
    
		}
    return buffer.toString ();
		

	}


}