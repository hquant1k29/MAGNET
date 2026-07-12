public class GPTCloneBench  {

 public String getName(String value) {
	
    String high, low;
		
    int index = value.length() - getPartDivider();
		
    high = index > 0 ? value.substring (0, index) : "";
		
    low = value.substring(index);
		
    return getFormatedName(high, low);
		

	}


}