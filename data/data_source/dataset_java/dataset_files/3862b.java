public class GPTCloneBench  {

public String getName (String value)  {
	
    StringBuilder buffer = new StringBuilder ();
		
    String high, low;
		
    if (value.length () < getPartDivider ())  {
		
        high = "";
			
        low = value;
			
    
		} else  {
		
        int index = value.length () - getPartDivider ();
			
        high = value.substring (0, index);
			
        low = value.substring (index);
			
    
		}
    String highName = this.getHighProcessor ().getName (high);
		
    String lowName = this.getLowProcessor ().getName (low);
		
    if (highName.length () > 0)  {
		
        buffer.append (highName);
			
        buffer.append (SEPARATOR);
			
        buffer.append (getToken ());
			
        if (lowName.length () > 0)  {
			
            buffer.append (SEPARATOR);
				
        
			}
    
		}
    if (lowName.length () > 0)  {
		
        buffer.append (lowName);
			
    
		}
    return buffer.toString ();
		

	}


}