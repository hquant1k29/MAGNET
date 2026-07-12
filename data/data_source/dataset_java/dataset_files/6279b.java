public class GPTCloneBench  {

 public String getName (String value)  {
	
    StringBuilder buffer = new StringBuilder ();
		
    int startIndex, endIndex;
		
    if (value.length () < getPartDivider ())  {
		
        startIndex = 0;
			
        endIndex = value.length ();
			
    
		} else  {
		
        startIndex = 0;
			
        endIndex = getPartDivider ();
			
    
		}
    String highName = getHighProcessor ().getName (value.substring (startIndex, endIndex));
		
    String lowName = getLowProcessor ().getName (value.substring (endIndex));
		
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