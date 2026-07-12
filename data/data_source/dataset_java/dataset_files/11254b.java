public class GPTCloneBench  {

 public String getName(String value) {
	
    String high, low;
		
    if(value.length() < getPartDivider()) {
		
        high = "";
			
        low = value;
			
    
		} else  {
		
        int index = value.length() - getPartDivider();
			
        high = value.substring(0, index);
			
        low = value.substring(index);
			
    
		}
    String[] arr =  {
		getHighProcessor().getName(high), getToken(), getLowProcessor().getName(low)
		};    return String.join(SEPARATOR, arr);
		

	}


}