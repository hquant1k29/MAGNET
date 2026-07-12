public class GPTCloneBench  {

public String getNameType4(String value)  {
	
    StringBuilder buffer = new StringBuilder ();
		
    String high, low;
		
    if (value.length () < getPartDividerType4 ())  {
		
        high = "";
			
        low = value;
			
    
		} else  {
		
        int index = value.length () - getPartDividerType4 ();
			
        high = value.substring (0, index);
			
        low = value.substring (index);
			
    
		}
    String highName = getHighProcessorType4().getName (high);
		
    String lowName = getLowProcessorType4().getName (low);
		
    if (! "".equals (highName))  {
		
        buffer.append (highName);
			
        buffer.append (SEPARATOR);
			
        buffer.append (getTokenType4 ());
			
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