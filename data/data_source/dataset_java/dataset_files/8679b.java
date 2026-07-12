public class GPTCloneBench  {

 public String getName (String value)  {
	
    StringBuilder buffer = new StringBuilder ();
		
    if (value.length() == 1) {
		
        buffer.append(getHighProcessor().getName(value));
			
    
		}
    else  {
		
        int index = value.length() / getPartDivider();
			
        String high = value.substring(0, index);
			
        String low = value.substring(index);
			
        String highName = getHighProcessor().getName(high);
			
        String lowName = getLowProcessor().getName(low);
			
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
    
		}
    return buffer.toString ();
		

	}


}