public class GPTCloneBench  {

 public String getName (String value)  {
	
    StringBuilder buffer = new StringBuilder ();
		
    int num;
		
    if (value == null)  {
		 
        num = 0;
			
    
		} else if (value.length () > 4)  {
		
        num = Integer.parseInt(value.substring(value.length() - 4), 10);
			
    
		} else  {
		
        num = Integer.parseInt(value, 10);
			
    
		}
    num %= 1000;
		
    if (num >= 100)  {
		
        buffer.append (unitProcessor.getName (num / 100));
			 
        buffer.append (SEPARATOR);
			 
        buffer.append (SCALE.getName (EXPONENT));
			 
    
		}
    String tensName = tensProcessor.getName (num % 100);
		
    if (! "".equals (tensName) && (num >= 100))  {
		
        buffer.append (SEPARATOR);
			
    
		} 
    buffer.append (tensName);
		 
    return buffer.toString ();
		 

	}


}