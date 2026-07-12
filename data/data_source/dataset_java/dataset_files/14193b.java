public class GPTCloneBench  {

 public String getName (String value)  {
	
   String result = "";
		
   String high = "";
		
   String low = "";
		
   int partDivider = getPartDivider();
		
   
   // Check if length of value is less than partDivider
   if (value.length() < partDivider)  {
		
      high = "";
			
      low = value;
			
   
		} else  {
		
      int index = value.length() - partDivider;
			
      high = value.substring(index);
			
      low = value.substring(0, index);
			
   
		}
   
   // Get name for high and low
   String highName = getHighProcessor().getName(high);
		
   String lowName = getLowProcessor().getName(low);
		
   
   
   if (!highName.equals(""))  {
		
      result += highName + SEPARATOR + getToken();
			
      if (!lowName.equals(""))  {
			
         result += SEPARATOR;
				
      
			}
   
		}
   
   if (!lowName.equals(""))  {
		
      result += lowName;
			
   
		}
   return result;
		

	}


}