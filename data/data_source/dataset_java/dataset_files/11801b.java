public class GPTCloneBench  {

public String getName (String value)  {
	
    int divider = getPartDivider();
		
    if (divider >= 0)  {
		
        String high = value.substring(0, divider);
			
        String low = value.substring(divider);
			
        return getHighProcessor().getName(high) + SEPARATOR + getToken() + SEPARATOR + getLowProcessor().getName(low);
			
    
		} else  {
		
        return value;
			
    
		}

	}


}