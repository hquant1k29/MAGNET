public class GPTCloneBench  {

 public String getName(String value) {
	
    String high = (value.length() < getPartDivider()) ? "" : value.substring(0, value.length() - getPartDivider());
		
    String low = value.substring(value.length() - getPartDivider());
		
    return processName(high, low);
		

	}


}