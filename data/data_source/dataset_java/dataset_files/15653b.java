public class GPTCloneBench  {

public String getName (String value)  {
	
    String[] parts = value.split(getPartDivider());
		
    String highPart = parts[0];
		
    String lowPart = parts[1];
		
    return getHighProcessor().getName(highPart) + SEPARATOR + getToken() + SEPARATOR + getLowProcessor().getName(lowPart);
		

	}


}