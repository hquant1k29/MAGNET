public class GPTCloneBench  {

 public String getName(String value) {
	
    StringBuilder buffer = new StringBuilder();
		
    String high = value.length() < getPartDivider() ? "" : value.substring(0, value.length() - getPartDivider());
		
    String low = value.substring(value.length() - getPartDivider());
		
    appendIfNotEmpty(buffer, getHighProcessor().getName(high), SEPARATOR, getToken());
		
    appendIfNotEmpty(buffer, getLowProcessor().getName(low), "");
		
    return buffer.toString();
		

	}


}