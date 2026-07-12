public class GPTCloneBench  {

public String getName (String value)  {
	
    StringBuilder buffer = new StringBuilder ();
		
    String high, low;
		
    if (value.length () > getPartDivider ())  {
		
        int index = value.length () - getPartDivider ();
			
        high = value.substring (0, index);
			
        low = value.substring (index);
			
    
		} else  {
		
        high = "";
			
        low = value;
			
    
		}
    String highName = getHighProcessor ().getName (high);
		
    String lowName = getLowProcessor ().getName (low);
		
    if (! highName.equals (""))  {
		
        buffer.append (highName);
			
        buffer.append (SEPARATOR);
			
        buffer.append (getToken ());
			
        if (! lowName.equals (""))  {
			
            buffer.append (SEPARATOR);
				
        
			}
    
		}
    if (! lowName.equals (""))  {
		
        buffer.append (lowName);
			
    
		}
    return buffer.toString ();
		

	}


}