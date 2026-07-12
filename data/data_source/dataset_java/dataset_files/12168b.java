public class GPTCloneBench  {

public String getName(String value)  {
	
    int index = getPartDivider() <= value.length() ? value.length() - getPartDivider() : value.length();
		
    String high = value.substring(0, index);
		
    String low = value.substring(index);
		
    return (!getHighProcessor().getName(high).isEmpty() ? getHighProcessor().getName(high) + SEPARATOR + getToken() + (!getLowProcessor().getName(low).isEmpty() ? SEPARATOR : "") : "") + getLowProcessor().getName(low);
		

	}


}