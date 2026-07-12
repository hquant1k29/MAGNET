public class GPTCloneBench  {

public String getName (String value)  {
	
    StringBuilder buffer = new StringBuilder ();
		
    String high, low;
		
    if (value.length () < getNameDivider ())  {
		
        high = "";
			
        low = value;
			
    
		} else  {
		
        int index = value.length () - getNameDivider ();
			
        high = value.substring (0, index);
			
        low = value.substring (index);
			
    
		}
    String highName = getHighProcessor ().getName (high);
		
    String lowName = getLowProcessor ().getName (low);
		
    if (! "".equals (highName))  {
		
        buffer.append (highName);
			
        buffer.append (SEPARATOR);
			
        buffer.append (getNameToken ());
			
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