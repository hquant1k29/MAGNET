public class GPTCloneBench  {

public String getName(String value) {
	
    StringBuilder buffer = new StringBuilder();
		
    int index = (value.length() < getPartDivider()) ? 0 : value.length() - getPartDivider();
		
    String high = value.substring(0, index);
		
    String low = value.substring(index);
		
    String highName = getHighProcessor().getName(high);
		
    String lowName = getLowProcessor().getName(low);
		
    buffer.append(!"".equals(highName) ? highName + SEPARATOR + getToken() + (!"".equals(lowName) ? SEPARATOR : "") : "");
		
    buffer.append(!"".equals(lowName) ? lowName : "");
		
    return buffer.toString();
		

	}


}