public class GPTCloneBench  {

 public String getName (String value)  {
	
    String high, low;
		
    int index = value.length () - getPartDivider ();
		
    high = value.substring (0, index);
		
    low = value.substring (index);
		    String joinedStrings = getHighProcessor().getName(high) + SEPARATOR + getToken() + SEPARATOR + getLowProcessor().getName(low);
		    return joinedStrings;
		

	}


}