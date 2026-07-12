public class GPTCloneBench  {

public String getName(String value)  {
	
    int index = getPartDivider() > value.length() ? value.length() : value.length() - getPartDivider();
		
    String high = getHighProcessor().getName(value.substring(0, index));
		
    String low = getLowProcessor().getName(value.substring(index));
		
    return ("".equals(high) ? "" : high + SEPARATOR + getToken()) + ("".equals(low) ? "" : low);
		

	}


}