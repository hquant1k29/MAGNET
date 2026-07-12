public class GPTCloneBench  {

public String getName(String value)  {
	
    StringBuilder buffer = new StringBuilder();
		
    int divider = getPartDivider();
		
    divider = Math.min(divider, value.length());
		
    String high = getHighProcessor().getName(value.substring(0, value.length() - divider));
		
    String low = getLowProcessor().getName(value.substring(value.length() - divider));
		
    return buffer.append(high).append(SEPARATOR).append(getToken()).append(SEPARATOR).append(low).toString().replaceAll(" +" + SEPARATOR, "");
		

	}


}