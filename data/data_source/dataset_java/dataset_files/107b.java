public class GPTCloneBench  {

public String getName (String value)  {
	
    StringBuilder buffer = new StringBuilder ();
		
    String high, low;
		
    if (value.length () > getPartDivider ())  {
		
        int index = value.length () - getPartDivider ();
			
        low = value.substring (index);
			
        high = value.substring (0, index);
			
    
		} else  {
		
        high = "";
			
        low = value;
			
    
		}
    String highName = getHighProcessor ().getName (high);
		
    String lowName = getLowProcessor ().getName (low);
		
    if (! highName.isEmpty ())  {
		
        buffer.append (highName);
			
        buffer.append (SEPARATOR);
			
        buffer.append (getToken ());
			
        if (! lowName.isEmpty ())  {
			
            buffer.append (SEPARATOR);
				
        
			}
    
		}
    if (! lowName.isEmpty ())  {
		
        buffer.append (lowName);
			
    
		}
    return buffer.toString ();
		

	}


}