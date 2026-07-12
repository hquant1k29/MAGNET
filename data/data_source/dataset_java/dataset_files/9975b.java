public class GPTCloneBench  {

 public String getName(String value) {
	
    if (value.length() < getPartDivider()) {
		
        return getLowProcessor().getName(value);
			
    
		}    int index = value.length() - getPartDivider();
		
    String highName = getHighProcessor().getName(value.substring(0, index));
		
    String lowName = getLowProcessor().getName(value.substring(index));
		    return highName + SEPARATOR + getToken() + SEPARATOR + lowName;
		

	}


}