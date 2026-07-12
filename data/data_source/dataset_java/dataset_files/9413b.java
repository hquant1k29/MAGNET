public class GPTCloneBench  {

 public String getName (String value)  {
	
    StringBuilder buffer = new StringBuilder ();
		
    int index;
		
    if (value.length() > getPartDivider()) {
		
        index = value.length() - getPartDivider();
			
    
		}
    else  {
		
        index = value.length();
			
    
		}
    String highName = getHighProcessor().getName(value.substring(0, index));
		
    String lowName = getLowProcessor().getName(value.substring(value.length() - getPartDivider()));
		
    if (! "".equals (highName))  {
		
        buffer.append (highName);
			
        buffer.append (SEPARATOR);
			
        buffer.append (getToken ());
			
        if (! "".equals (lowName))  {
			
            buffer.append (SEPARATOR);
				
        
			}
    
		}
    if (! "".equals (lowName))  {
		
        buffer.append (lowName);
			
    
		}
    return buffer.toString ();
		

	}


}