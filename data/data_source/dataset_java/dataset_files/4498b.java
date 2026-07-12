public class GPTCloneBench  {

 public String getName (String val)  {
	
    StringBuilder output = new StringBuilder();
		
    String upper, lower;
		
    if (val.length() < getPartDivider())  {
		
        upper = "";
			
        lower = val;
			
    
		} else  {
		
        int pos = val.length() - getPartDivider();
			
        upper = val.substring(0, pos);
			
        lower = val.substring(pos);
			
    
		}
    String highName = getHighProcessor().getName(upper);
		
    String lowName = getLowProcessor().getName(lower);
		
    if (!highName.equals(""))  {
		
        output.append(highName);
			
        output.append(SEPARATOR);
			
        output.append(getToken());
			
        if (!lowName.equals(""))  {
			
            output.append(SEPARATOR);
				
        
			}
    
		}
    if (!lowName.equals(""))  {
		
        output.append(lowName);
			
    
		}
    return output.toString ();
		

	}


}