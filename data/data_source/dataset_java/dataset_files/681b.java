public class GPTCloneBench  {

 public String getName (String value)  {
	
    StringBuilder buffer = new StringBuilder ();
		
    int index = value.length () - getPartDivider ();
		
    String highName, lowName;
		
    if (value.length () < getPartDivider ())  {
		
        highName = "";
			
        lowName = value;
			
    
		} else  {
		
        highName = value.substring (0, index);
			
        lowName = value.substring (index);
			
    
		}
    highName = getHighProcessor().getName (highName);
		
    lowName = getLowProcessor().getName (lowName);
		
    if (!highName.isEmpty ())  {
		
        buffer.append (highName);
			
        buffer.append (SEPARATOR);
			
        buffer.append (getToken ());
			
    
		}
    if (highName.isEmpty() || !lowName.isEmpty())  {
		
        buffer.append (SEPARATOR);
			
    
		}
    if (!lowName.isEmpty ())  {
		
        buffer.append (lowName);
			
    
		}
    return buffer.toString ();
		

	}


}