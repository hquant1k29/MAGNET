public class GPTCloneBench  {

 public String getName (String value)  {
	
   StringBuilder buffer = new StringBuilder ();
		
   String high, low;
		
   int partDivider = getPartDivider ();
		
   int valueLength = value.length ();
		
   if (valueLength >= partDivider)  {
		
      int index = valueLength - partDivider;
			
      high = value.substring (0, index);
			
      low = value.substring (index);
			
   
		} else  {
		
      high = "";
			
      low = value;
			
   
		}
   String highName = getHighProcessor ().getName (high);
		
   String lowName = getLowProcessor ().getName (low);
		
   if (highName.length () != 0)  {
		
      buffer.append (highName);
			
      buffer.append (SEPARATOR);
			
      buffer.append (getToken ());
			
      if (lowName.length () != 0)  {
			
         buffer.append (SEPARATOR);
				
      
			}
   
		}
   if (lowName.length () != 0)  {
		
      buffer.append (lowName);
			
   
		}
   return buffer.toString ();
		

	}


}