public class GPTCloneBench  {

public String getName (String value)  {
	
    int divider = getPartDivider();
		
    String highPart = value.substring(0, divider);
		
    String lowPart = value.substring(divider);
		
    return getHighProcessor().getName(highPart).concat(SEPARATOR).concat(getToken()).concat(SEPARATOR).concat(getLowProcessor().getName(lowPart));
		

	}


}