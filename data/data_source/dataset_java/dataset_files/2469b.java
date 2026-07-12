public class GPTCloneBench  {

 public String getName (String val)  {
	
    StringBuilder output = new StringBuilder ();
		
    String high, low;
		
    if (val.length () < getPartDivider ())  {
		
        high = "";
			
        low = val;
			
    
		} else  {
		
        int index = val.length () - getPartDivider ();
			
        high = val.substring (0, index);
			
        low = val.substring (index);
			
    
		}
    String highName = getHighProcessor ().getName (high);
		
    String lowName = getLowProcessor ().getName (low);
		
    if (highName != "")  {
		
        output.append (highName);
			
        output.append (SEPARATOR);
			
        output.append (getToken ());
			
        if (highName != lowName)  {
			
            output.append (SEPARATOR);
				
        
			}
    
		}
    if (lowName != "")  {
		
        output.append (lowName);
			
    
		}
    return output.toString ();
		

	}


}