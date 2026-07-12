public class GPTCloneBench  {

 public String getName (String value)  {
	
    int index = 0;
		
    int partDivider = getPartDivider();
		
    StringBuilder buffer = new StringBuilder();
		
    String high, low, highName, lowName;
		    if (value.length() < partDivider)  {
		
        high = "";
			
        low = value;
			
    
		}
    else  {
		
        index = value.length() - partDivider;
			
        high = value.substring(0, index);
			
        low = value.substring(index);
			
    
		}    highName = getHighProcessor().getName(high);
		
    lowName = getLowProcessor().getName(low);
		
    if (!highName.equals(""))  {
		
        buffer.append(highName);
			
        buffer.append(SEPARATOR);
			
        buffer.append(getToken());
			
        if (!lowName.equals(""))  {
			
            buffer.append(SEPARATOR);
				
        
			}
    
		}
    if (!lowName.equals(""))  {
		
        buffer.append(lowName);
			
    
		}
    return buffer.toString();
		

	}


}