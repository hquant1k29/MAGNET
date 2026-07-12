public class GPTCloneBench  {

 public String getName(String value) {
	
    String[] parts = value.split(SEPARATOR);
		
    if (value.length() < getPartDivider()) {
		
        String high = "";
			
        String low = value;
			
    
		} else  {
		
        int index = value.length() - getPartDivider();
			
        String high = value.substring(0, index);
			
        String low = value.substring(index);
			
    
		}    String highName = getHighProcessor().getName(high);
		
    String lowName = getLowProcessor().getName(low);
		
    String joinedStrings = highName + SEPARATOR + getToken() + SEPARATOR + lowName;
		    return joinedStrings;
		

	}


}