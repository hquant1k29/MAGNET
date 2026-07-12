public class GPTCloneBench  {

public String getName(String value)  {
	
    int len = value.length();
		
    int index = len < getPartDivider () ? len : len - getPartDivider ();
		
    String high = value.substring (0, index);
		
    String low = value.substring (index);
		
    String processedHigh = getHighProcessor().getName(high);
		
    String processedLow = getLowProcessor().getName(low);
		
    return String.join(SEPARATOR, Arrays.asList(processedHigh, getToken(), processedLow));
		

	}


}