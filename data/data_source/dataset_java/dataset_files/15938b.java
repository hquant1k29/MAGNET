public class GPTCloneBench  {

public String getName (String value)  {
	
    String high = getHighProcessor().getName(value.substring (0, value.length() - getPartDivider()));
		
    String low = getLowProcessor ().getName(value.substring (value.length() - getPartDivider()));
		
    return new StringBuilder(high.equals("") ? "" : high + SEPARATOR + getToken() + (low.equals("") ? "" : SEPARATOR))
           .append(low.equals("") ? "" : low)
           .toString();
		

	}


}