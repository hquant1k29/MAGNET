public class GPTCloneBench  {

public String generateName (String value)  {
	
    StringBuilder buffer = new StringBuilder();
		 
    String high, low;
		
    if (value.length() < getPartDivider())  {
		
        low = value;
			
        high = "";
			
    
		} else  {
		
        int index = value.length() - getPartDivider();
			
        high = value.substring(0, index);
			
        low = value.substring(index);
			
    
		}
    String highName = getHighProcessor().generateName(high);
		
    String lowName = getLowProcessor().generateName(low);
		
    if(!highName.equals(""))  {
		
        buffer.append(highName).append(SEPARATOR).append(getToken());
			 
        if (!lowName.equals(""))  {
			
            buffer.append(SEPARATOR);
				
        
			}
    
		}
    if(!lowName.equals(""))  {
		
        buffer.append(lowName);
			
    
		}
    return buffer.toString();
		

	}


}