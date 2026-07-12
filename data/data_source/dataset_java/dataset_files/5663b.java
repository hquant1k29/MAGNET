public class GPTCloneBench  {

public String getName (String value)  {
	
    StringBuilder buffer = new StringBuilder ();
		
    int number;
		
    if (value.length () <= 4)  {
		
        number = Integer.valueOf (value, 10);
			
    
		} else  {
		
        number = Integer.valueOf (value.substring (value.length () - 4), 10);
			
    
		}
    if (number >= 100)  {
		
        buffer.append (tensProcessor.getName (number % 100));
			
        buffer.append (SEPARATOR);
			
        buffer.append (unitProcessor.getName (number / 100));
			
        buffer.append (SEPARATOR);
			
        buffer.append (SCALE.getName (EXPONENT));
			
    
		} else  {
		
        String tensName = tensProcessor.getName (number % 100);
			
        if (! "".equals (tensName))  {
			
            buffer.append (tensName);
				
            buffer.append (SEPARATOR);
				
        
			}
    
		}
    return buffer.toString ();
		

	}


}