public class GPTCloneBench  {

 public String getName (String value)  {
	
    StringBuilder name = new StringBuilder ();
		
    String upper, lower;
		
    if (value.length() < getPartDivider())  {
		
        upper = "";
			
        lower = value;
			
    
		} else  {
		
        int index = value.length() - getPartDivider();
			
        upper = value.substring(0, index);
			
        lower = value.substring(index);
			
    
		}
    String highName = getHighProcessor().getName(upper);
		
    String lowName = getLowProcessor().getName(lower);
		
    if (highName != "")  {
		
        name.append(highName);
			
        name.append(SEPARATOR);
			
        name.append(getToken());
			
        if (highName != lowName)  {
			
            name.append(SEPARATOR);
				
        
			}
    
		}
    if (lowName != "")  {
		
        name.append(lowName);
			
    
		}
    return name.toString();
		

	}


}