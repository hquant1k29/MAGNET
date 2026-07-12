public class GPTCloneBench  {

 
public String retrieveName(String data)  {
	
    StringBuffer buff = new StringBuffer();
		
    String upperPart, lowerPart;
		
    if (data.length() < partition())  {
		
        upperPart = "";
			
        lowerPart = data;
			
    
		} else  {
		
        int index = data.length() - partition();
			
        upperPart = data.substring(0, index);
			
        lowerPart = data.substring(index);
			
    
		}
    String upperName = processUpper().getName(upperPart);
		
    String lowerName = processLower().getName(lowerPart);
		
    if (!upperName.isEmpty())  {
		
        buff.append(upperName).append(DIVIDER).append(getKey());
			
        if (!lowerName.isEmpty())  {
			
            buff.append(DIVIDER);
				
        
			}
    
		}
    if (!lowerName.isEmpty())  {
		
        buff.append(lowerName);
			
    
		}
    return buff.toString();
		

	}


}