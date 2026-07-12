public class GPTCloneBench  {

public String getName(String value)  {
	
    int index = getPartDivider() > value.length() ? value.length() : value.length() - getPartDivider();
		
    String high = value.substring(0, index);
		
    String low = value.substring(index);
		
    return (high.equals("") ? "" : getHighProcessor().getName(high) + SEPARATOR + getToken() + (low.equals("") ? "" : SEPARATOR)) + getLowProcessor().getName(low);
		

	}


}