public class GPTCloneBench  {

public String getName(String value) {
	
    int divider = getPartDivider (), len = value.length ();
		
    int index = len >= divider ? len - divider : len;
		
    String high = getHighProcessor().getName(value.substring(0, index));
		
    String low = getLowProcessor().getName(value.substring(index));
		
    return (!high.isEmpty() ? high + SEPARATOR + getToken() + (!low.isEmpty() ? SEPARATOR : "") : "" ) + low;
		

	}


}