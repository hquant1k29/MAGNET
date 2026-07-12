public class GPTCloneBench  {

 public String getName(String value)  {
	
   StringBuilder result = new StringBuilder();
		
   String high, low;
		
   int divider = getPartDivider();
		
   if(value.length() < divider)  {
		
      high = "";
			
      low = value;
			
   
		} else  {
		
      high = value.substring(0, value.length() - divider);
			
      low = value.substring(value.length() - divider);
			
   
		}
   
   String highName = getHighProcessor().getName(high);
		
   String lowName = getLowProcessor().getName(low);
		
   
   // Check if highName string isn't empty
   if (!highName.equals(""))  {
		
      result.append(highName).append(SEPARATOR).append(getToken());
			
      // Check if lowName string isn't empty
      if (!lowName.equals(""))  {
			
         result.append(SEPARATOR);
				
      
			}
   
		}
   if (!lowName.equals(""))  {
		
      result.append(lowName);
			
   
		}
   return result.toString();
		

	}


}