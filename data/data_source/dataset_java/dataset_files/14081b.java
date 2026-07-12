public class GPTCloneBench  {

public String getName(String value)  {
	
    String high, low;
		
    int index = value.length() < getPartDivider() ? value.length() : value.length() - getPartDivider();
		
    high = value.substring(0, index);
		
    low = value.substring(index);
		
    return String.format("%s%s%s%s", getHighProcessor().getName(high), !high.isEmpty() && !low.isEmpty() ? SEPARATOR : "", getToken(), getLowProcessor().getName(low));
		

	}


}