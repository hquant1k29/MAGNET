public class GPTCloneBench  {

public String getName (String val)  {
	
    StringBuilder buff = new StringBuilder ();
		
    int num;
		
    if ("".equals (val))  {
		
        num = 0;
			
    
		} else if (val.length () > 4)  {
		
        num = Integer.valueOf (val.substring (val.length () - 4), 10);
			
    
		} else  {
		
        num = Integer.valueOf (val, 10);
			
    
		}
    num %= 1000;
		
    if (num >= 100)  {
		
        buff.append (unitProcessor.getName (num / 100));
			
        buff.append (SEPARATOR);
			
        buff.append (SCALE.getName (EXPONENT));
			
    
		}
    String tensName = tensProcessor.getName (num % 100);
		
    if (! "".equals (tensName) && (num >= 100))  {
		
        buff.append (SEPARATOR);
			
    
		}
    buff.append (tensName);
		
    return buff.toString ();
		

	}


}