public class GPTCloneBench  {

public String getName(String value)  {
	
    String result = "";
		
    int index = value.length() - getPartDivider();
		
    String high = index > 0 ? value.substring(0, index) : "";
		
    String low = index > 0 ? value.substring(index) : value;
		
    String highName = getHighProcessor().getName(high);
		
    String lowName = getLowProcessor().getName(low);
		
    if (!highName.equals("")) result += highName + SEPARATOR + getToken() + (lowName.equals("") ? "" : SEPARATOR);
		
    if (!lowName.equals("")) result += lowName;
		
    return result;
		

	}


}