public class GPTCloneBench  {

public String getName (String value)  {
	
    int divider = value.indexOf(getPartDivider());
		
    String high = value.substring(0, divider);
		
    String low = value.substring(divider + 1);
		
    return String.format("%s%s%s%s", getHighProcessor().getName(high), SEPARATOR, getToken(), getLowProcessor().getName(low));
		

	}


}