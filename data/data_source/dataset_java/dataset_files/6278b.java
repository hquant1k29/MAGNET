public class GPTCloneBench  {

 public String getName (String value)  {
	
    StringBuilder buffer = new StringBuilder ();
		
    int endIndex = value.length() / getPartDivider ();
		
    int startIndex = 0;
		
    String highName = getHighProcessor().getName(value.substring(startIndex, endIndex));
		
    String lowName = getLowProcessor().getName(value.substring(endIndex));
		
    if (! "".equals (highName))  {
		
        buffer.append (highName);
			
        buffer.append (SEPARATOR);
			
        buffer.append (getToken ());
			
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