public class GPTCloneBench  {

 public String getName(String value) {
	
    if(value.length() < getPartDivider()) {
		
        return getLowProcessor().getName(value);
			
    
		}    int index = value.length() - getPartDivider();
		
    String high = value.substring(0, index);
		
    String low = value.substring(index);
		    return getHighProcessor().getName(high) + SEPARATOR + getToken() + SEPARATOR + getLowProcessor().getName(low);
		

	}


}