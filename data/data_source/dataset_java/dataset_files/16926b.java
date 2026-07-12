public class GPTCloneBench  {

 public String getName(String value) {
	
    String high = value.length() < getPartDivider() ? "" : value.substring (0, value.length() - getPartDivider());
		
    String low = value.substring(value.length() - getPartDivider());
		
    String highName = getHighProcessor().getName (high);
		
    String lowName = getLowProcessor().getName (low);
		
    return (!"".equals(highName) ? highName + SEPARATOR + getToken() + (!"".equals(lowName) ? SEPARATOR : "") : "") + (!"".equals(lowName) ? lowName : "");
		

	}


}