public class GPTCloneBench  {

 public String getName (String value)  {
	
	StringBuilder output = new StringBuilder();
		
	String high, low;
		
	int partition;
		
	
	if (value.length() < getPartDivider())  {
		
		high = "";
			
		low = value;
			
	
		} else  {
		
		partition = value.length() - getPartDivider();
			
		high = value.substring(0, partition);
			
		low = value.substring(partition);
			
	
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