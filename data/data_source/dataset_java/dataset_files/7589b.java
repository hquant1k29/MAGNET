public class GPTCloneBench  {

 public String getName (String value)  {
	
    StringBuilder buffer = new StringBuilder ();
		
    int totalLength = value.length();
		
    int partDivider = getPartDivider();
		
    if (totalLength >= partDivider)  {
		
        String prefix = value.substring(0, totalLength - partDivider);
			
        String suffix = value.substring(totalLength - partDivider);
			
        String highName = getHighProcessor().getName(prefix);
			
        String lowName = getLowProcessor().getName(suffix);
			
        if (!highName.isEmpty())  {
			
            buffer.append(highName);
				
            buffer.append(SEPARATOR);
				
            buffer.append(getToken());
				
            buffer.append(SEPARATOR);
				
        
			}
        if (!lowName.isEmpty())  {
			
            buffer.append(lowName);
				
        
			}
    
		} else  {
		
        String lowName = getLowProcessor().getName(value);
			
        buffer.append(lowName);
			
    
		}
    return buffer.toString();
		

	}


}