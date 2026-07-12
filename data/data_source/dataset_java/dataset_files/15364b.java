public class GPTCloneBench  {

public String getName(String value)  {
	
    String high="", low="";
		
    if (value.length () >= getPartDivider ())  {
		
        int index = value.length () - getPartDivider ();
			
        high = value.substring (0, index);
			
        low = value.substring (index);
			
    
		}
    String names = Stream.of(high.isEmpty() ? "" : getHighProcessor().getName(high), getToken(), low.isEmpty() ? "" : getLowProcessor().getName(low)).filter(s -> !s.isEmpty()).collect(Collectors.joining(SEPARATOR));
		
    return names;
		

	}


}