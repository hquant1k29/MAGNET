public class GPTCloneBench  {

 public String getName(String value) {
	
    if (value.length() < getPartDivider()) {
		
        return getLowProcessor().getName(value);
			
    
		}
    else  {
		
        String highName = getHighProcessor().getName(value.substring(0,value.length() - getPartDivider()));
			
        String lowName =  getLowProcessor().getName(value.substring(value.length() - getPartDivider()));
			
        return highName + lowName;
			
    
		}

	}


}