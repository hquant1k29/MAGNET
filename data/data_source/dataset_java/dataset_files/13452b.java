public class GPTCloneBench  {

  public String getName(String value)  {
	
    StringBuilder buffer = new StringBuilder();
		
    String high, low;
		
    if (value.length() < getPartDivider())  {
		
        high = "";
			
        low = value;
			
    
		} else  {
		
        high = value.substring(0, value.length() - getPartDivider());
			
        low = value.substring(value.length() - getPartDivider());
			
    
		}
    String highName = getHighProcessor().getName(high);
		
    String lowName = getLowProcessor().getName(low);
		
    if (highName.length() > 0) buffer.append(highName).append(SEPARATOR).append(getToken());
		
    if (lowName.length() > 0) buffer.append(SEPARATOR).append(lowName);
		
    return buffer.toString();
		

	}


}