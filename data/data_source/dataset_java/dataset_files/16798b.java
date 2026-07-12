public class GPTCloneBench  {

 public String getName(String value) {
	
    String[] parts = value.split(SEPARATOR);
		 
    String high = "", low = value;
		
    int index = value.length() - getPartDivider();
		
    if (value.length() >= getPartDivider()) {
		
        high = value.substring(0, index);
			
        low = value.substring(index);
			
    
		}    String highName = getHighProcessor().getName(high);
		
    String lowName = getLowProcessor().getName(low);
		    return highName + SEPARATOR + getToken() + SEPARATOR + lowName;
		

	}


}