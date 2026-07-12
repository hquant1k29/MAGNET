public class GPTCloneBench  {

 public String getName (String value)  {
	
	StringBuilder output = new StringBuilder();
		
	String high, low;
		
	int point;
		
	
	if (value.length() < getPartDivider())  {
		 
		high = "";
			
		low = value;
			
	
		} else  {
		
		point = value.length() - getPartDivider();
			
		high = value.substring(0, point);
			
		low = value.substring(point);
			
	
		}
	
	String highName = getHighProcessor().getName(high);
		
	String lowName = getLowProcessor().getName(low);
		
	
	if (!highName.isEmpty())  {
		 
		output.append(highName);
			
		output.append(SEPARATOR);
			
		output.append(getToken());
			
		
		if (!lowName.isEmpty())  {
			
			output.append(SEPARATOR);
				
		
			}
    
		}
    
	if (!lowName.isEmpty())  {
		
		output.append(lowName);
			
	
		}
	
	return output.toString();
		

	}


}