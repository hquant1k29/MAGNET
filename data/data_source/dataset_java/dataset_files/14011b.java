public class GPTCloneBench  {

public String getName(String value)  {
	
    StringBuilder buffer = new StringBuilder();
		
    String high = "", low = value;
		    if (value.length() >= getPartDivider())  {
		
        int index = value.length() - getPartDivider();
			
        high = value.substring(0, index);
			
        low = value.substring(index);
			
    
		}    String highName = getHighProcessor().getName(high);
		
    String lowName = getLowProcessor().getName(low);
		    if (!highName.isEmpty())  {
		
        buffer.append(String.format("%s%s%s ", highName, SEPARATOR, getToken()));
			
        if (!lowName.isEmpty())
            buffer.append(SEPARATOR);
			
    
		}    return lowName.isEmpty() ? buffer.toString() : buffer.append(lowName).toString();
		

	}


}