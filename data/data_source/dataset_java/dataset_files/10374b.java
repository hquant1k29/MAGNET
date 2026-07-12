public class GPTCloneBench  {

public String getName(String value)  {
	
    String low = "", high = "";
		
    int index = value.length() < getPartDivider() ? value.length() : value.length() - getPartDivider();
		
    high = value.substring(0, index);
		
    low = value.substring(index);
		 
    return Stream.of(!"".equals(getHighProcessor().getName(high)) ? getHighProcessor().getName(high) + SEPARATOR + getToken() : "", getLowProcessor().getName(low)
    ).filter(s -> !s.isEmpty()).collect(Collectors.joining(SEPARATOR));
	}


}