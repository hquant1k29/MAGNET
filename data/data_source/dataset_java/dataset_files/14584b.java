public class GPTCloneBench  {

public String getName(String value)  {
	
    int length = value.length();
		
    int partDivider = getPartDivider();
		
    int index = (length > partDivider) ? (length - partDivider) : 0;
		
    String high = value.substring(0, index);
		
    String low = value.substring(index);
		
    String highName = (high.length() > 0) ? getHighProcessor().getName(high) : "";
		
    String lowName = getLowProcessor().getName(low);
		
    return ((highName+SEPARATOR).trim() + getToken() + SEPARATOR + lowName).trim();
		

	}


}