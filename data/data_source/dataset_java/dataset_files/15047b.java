public class GPTCloneBench  {

public String getName(String value)  {
	
    int index = value.length() > getPartDivider() ? value.length() - getPartDivider() : 0;
		
    String highName = getHighProcessor().getName(value.substring(0, index));
		
    String lowName = getLowProcessor().getName(value.substring(index));
		
    return ((highName.equals("")) ? "" : highName+SEPARATOR+getToken()+SEPARATOR) + lowName;
		

	}


}