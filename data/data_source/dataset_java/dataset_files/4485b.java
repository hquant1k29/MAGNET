public class GPTCloneBench  {

 public String getName (String value)  {
	
    StringBuilder builder = new StringBuilder ();
		
    int num;
		
    if (value.equals (""))  {
		
        num = 0;
			
    
		} else if (value.length () > 4)  {
		
        num = Integer.valueOf (value.substring (value.length () - 4));
			
    
		} else  {
		
        num = Integer.valueOf (value);
			
    
		}
    num %= 1000;
		
    if (num >= 100)  {
		
        builder.append (unitProcessor.getName (num / 100));
			
        builder.append (SEPARATOR);
			
        builder.append (SCALE.getName (EXPONENT));
			
    
		}
    String tensName = tensProcessor.getName (num % 100);
		
    if (! tensName.equals ("") && (num >= 100))  {
		
        builder.append (SEPARATOR);
			
    
		}
    builder.append (tensName);
		
    return builder.toString ();
		

	}


}