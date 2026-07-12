public class GPTCloneBench  {

 public String getName (String value)  {
	
    StringBuilder buffer = new StringBuilder ();
		
    int partDivider = getPartDivider ();
		
    String highName, lowName;
		
    if (value.length () < partDivider)  {
		
        highName = "";
			
        lowName = value;
			
    
		} else  {
		
        int index = value.length () - partDivider;
			
        highName = value.substring (0, index);
			
        lowName = value.substring (index);
			
    
		}
    highName = getHighProcessor ().getName (highName);
		
    lowName = getLowProcessor ().getName (lowName);
		
    if (! highName.isEmpty ())  {
		
        buffer.append (highName);
			
        buffer.append (SEPARATOR);
			
        buffer.append (getToken ());
			
        buffer.append (SEPARATOR);
			
    
		}
    if (! lowName.isEmpty ())  {
		
        buffer.append (lowName);
			
    
		}
    return buffer.toString ();
		

	}


}