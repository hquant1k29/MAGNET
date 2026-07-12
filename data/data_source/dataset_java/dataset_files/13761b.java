public class GPTCloneBench  {

 public String getName(String value) {
	
    String high = value.length() < getPartDivider() ? "" : value.substring(0, value.length() - getPartDivider());
		
    String low = value.substring(value.length() - getPartDivider());
		
    String highName = appendNotEqualsEmpty(getHighProcessor().getName(high), SEPARATOR + getToken());
		
    String lowName = appendNotEqualsEmpty(getLowProcessor().getName(low), "");
		
    return highName + lowName;
		

	}


}