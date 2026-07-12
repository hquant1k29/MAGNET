public class GPTCloneBench  {

public String getName(String value)  {
	
    String result = "";
		
    int divider = getPartDivider();
		
    divider = Math.min(divider, value.length());
		
    result = getHighProcessor().getName(value.substring(0, value.length() - divider));
		
    result += SEPARATOR;
		
    result += getToken();
		
    result += SEPARATOR;
		
    result += getLowProcessor().getName(value.substring(value.length() - divider));
		
    return result.trim().replace(" " + SEPARATOR, "");
		

	}


}