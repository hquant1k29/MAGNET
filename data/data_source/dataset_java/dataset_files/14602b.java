public class GPTCloneBench  {

public String getName(String value)  {
	
    StringBuilder buffer = new StringBuilder();
		
    int partDivider = getPartDivider();
		
    String high = value.length() < partDivider ? "" : value.substring(0, value.length() - partDivider);
		
    String low =  value.length() < partDivider ? value : value.substring(value.length() - partDivider);
		    String highName = getHighProcessor().getName(high);
		
    String lowName = getLowProcessor().getName(low);
		    if (!highName.isEmpty()) buffer.append(highName).append(SEPARATOR).append(getToken()).append(lowName.isEmpty() ? "" : SEPARATOR);
		
    buffer.append(lowName);
		
    
    return buffer.toString();
		;
		

	}


}