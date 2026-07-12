public class GPTCloneBench  {

public String getName(String value)  {
	
    int index = Math.max(0, value.length() - getPartDivider());
		
    String high = getHighProcessor().getName(value.substring(0, index)).trim();
		
    String low = getLowProcessor().getName(value.substring(index)).trim();
		
    return (high + SEPARATOR + getToken() + SEPARATOR + low).replaceAll("^" + SEPARATOR + "|" + SEPARATOR + "$", "");
		

	}


}