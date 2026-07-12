public class GPTCloneBench  {

 public String getName(String value) {
	
    String high, low;
		
    if (value.length () < getPartDivider ())  {
		
        high = "";
			
        low = value;
			
    
		} else  {
		
        int index = value.length () - getPartDivider ();
			
        high = value.substring (0, index);
			
        low = value.substring (index);
			
    
		}
    String highName = getHighProcessor ().getName (high);
		
    String lowName = getLowProcessor ().getName (low);
		
    String[] str =  {
		highName, getToken (), lowName
		};    return String.join(SEPARATOR, str);
		

	}


}