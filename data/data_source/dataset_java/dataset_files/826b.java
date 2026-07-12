public class GPTCloneBench  {

 public String getName (String value)  {
	
    StringBuilder buffer = new StringBuilder ();
		
    int numVal;
		
    if ("".equals (value))  {
		
        numVal = 0;
			
    
		} else if (value.length () > 4)  {
		
        numVal = Integer.valueOf (value.substring (value.length () - 4), 10);
			
    
		} else  {
		
        numVal = Integer.valueOf (value, 10);
			
    
		}
    numVal %= 1000;
		
    if (numVal >= 100)  {
		
        buffer.append (numNameProcessor.getName (numVal / 100));
			
        buffer.append (DIVIDER);
			
        buffer.append (SCALE.getName (EXPONENT));
			
    
		}
    String tensName = nameToStringProcessor.getName (numVal % 100);
		
    if (! "".equals (tensName) && (numVal >= 100))  {
		
        buffer.append (DIVIDER);
			
    
		}
    buffer.append (tensName);
		
    return buffer.toString ();
		

	}


}