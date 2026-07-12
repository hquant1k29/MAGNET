public class GPTCloneBench  {

 public String getName (String value)  {
	
    StringBuilder name = new StringBuilder ();
		
    String high, low;
		
    if (value.length () < getPartDivider ())  {
		
        high = "";
			
        low = value;
			
    
		} else  {
		
        int index = value.length () - getPartDivider ();
			
        high = value.substring (0, index);
			
        low = value.substring (index);
			
    
		}
    String highName = getHighProcessor ().getName (high);
		
    String lowName = getLowProcessor ().getName (low);
		
    if (highName != "")  {
		
        name.append (highName);
			
        name.append (SEPARATOR);
			
        name.append (getToken ());
			
        if (highName != lowName)  {
			
            name.append (SEPARATOR);
				
        
			}
    
		}
    if (lowName != "")  {
		
        name.append (lowName);
			
    
		}
    return name.toString ();
		 

	}


}