public class GPTCloneBench  {

 public String getName (String val)  {
	
    StringBuilder output = new StringBuilder();
		
    String top, bottom;
		
    if (val.length() < getPartDivider())  {
		
        top = "";
			
        bottom = val;
			
    
		} else  {
		
        int pos = val.length() - getPartDivider();
			
        top = val.substring(0, pos);
			
        bottom = val.substring(pos);
			
    
		}
    String highName = getHighProcessor().getName(top);
		
    String lowName = getLowProcessor().getName(bottom);
		
    if (!highName.equals(""))  {
		
        output.append(highName);
			
        output.append(SEPARATOR);
			
        output.append(getToken());
			
        if (highName != lowName)  {
			
            output.append(SEPARATOR);
				
        
			}
    
		}
    if (!lowName.equals(""))  {
		
        output.append(lowName);
			
    
		}
    return output.toString ();
		

	}


}