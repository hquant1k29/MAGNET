public class GPTCloneBench  {

public String getName(String value)  {
	
    int partDivider = getPartDivider();
		
    String high = partDivider < value.length() ? value.substring(0, value.length()- partDivider) : "";
		
    String low = partDivider < value.length() ? value.substring(value.length()- partDivider) : value;
		
    return getHighProcessor().getName(high)+ SEPARATOR +getToken()+ SEPARATOR +getLowProcessor().getName(low).replace(" " + SEPARATOR, "");
		

	}


}