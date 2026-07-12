public class GPTCloneBench  {

public String getName (String value)  {
	
    int divider = Math.min(getPartDivider(), value.length());
		
    String highPart = value.substring(0, divider);
		
    String lowPart = value.substring(divider);
		
    return highPart.isEmpty() ? lowPart : highPart + SEPARATOR + getToken() + SEPARATOR + lowPart;
		

	}


}