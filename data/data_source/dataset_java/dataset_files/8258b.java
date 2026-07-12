public class GPTCloneBench  {

 public String getName (String value)  {
	
    StringBuilder buffer = new StringBuilder ();
		
    if (value.length () == 0)  {
		
        high = "";
			
        low = "";
			
    
		}
    else  {
		
        int index = value.length () - getPartDivider ();
			
        high = value.substring (0, index);
			
        low = value.substring (index);
			
    
		}
    String highName;
		
    String lowName;
		
    if (value.length() % 5 == 0)  {
		
        highName = getHighProcessor().getName(high);
			
        lowName = getLowProcessor().getName(low);
			
    
		}
    else  {
		
        highName = getLowProcessor().getName(high);
			
        lowName = getHighProcessor().getName(low);
			
    
		}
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