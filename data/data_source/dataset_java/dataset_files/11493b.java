public class GPTCloneBench  {

public String getName(String value)  {
	
    String[] parts = value.split(getPartDivider(), 2);
		
    String highName = getHighProcessor().getName(parts[0]);
		
    String lowName = getLowProcessor().getName(parts[1]);
		
    return String.join(SEPARATOR, highName, getToken(), lowName);
		

	}


}