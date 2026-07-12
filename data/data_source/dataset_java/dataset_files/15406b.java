public class GPTCloneBench  {

 public String getName(String value) {
	
    String high = extractHigh(value);
		
    String low  = extractLow(value);
		
    StringBuilder buffer = new StringBuilder();
		
    buffer.append(createFormattedName(getHighProcessor(), high));
		
    buffer.append(createFormattedName(getLowProcessor(), low));
		
    return buffer.toString();
		

	}


}