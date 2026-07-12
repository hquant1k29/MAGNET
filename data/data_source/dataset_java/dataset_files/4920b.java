public class GPTCloneBench  {

public String getName (String value)  {
	
    StringBuilder buffer = new StringBuilder ();
		
    String upper, lower;
		
    if (value.length () < getPartDivider ())  {
		
        upper = "";
			
        lower = value;
			
    
		} else  {
		
        int pos = value.length () - getPartDivider ();
			
        upper = value.substring (0, pos);
			
        lower = value.substring (pos);
			
    
		}
    String upperName = getHighProcessor ().getName (upper);
		
    String lowerName = getLowProcessor ().getName (lower);
		
    if (! upperName.isEmpty ())  {
		
        buffer.append (upperName);
			
        buffer.append (SEPARATOR);
			
        buffer.append (getToken ());
			
        if (! lowerName.isEmpty ())  {
			
            buffer.append (SEPARATOR);
				
        
			}
    
		}
    if (! lowerName.isEmpty ())  {
		
        buffer.append (lowerName);
			
    
		}
    return buffer.toString ();
		

	}


}