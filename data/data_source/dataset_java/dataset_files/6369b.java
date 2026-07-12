public class GPTCloneBench  {

 public String getName (String value)  {
	 
   StringBuilder buffer = new StringBuilder ();
		
   String high, low;
		
   int partDivider = getPartDivider ();
		
   if (value.length () >= partDivider)  {
		
      int index = value.length () - partDivider;
			
      // subtracting the dividier from length to get the index
      high = value.substring (0, index);
			 
      low = value.substring (index);
			 
   
		} else  {
		
      high = "";
			
      low = value;
			
   
		}
   String highName = getHighProcessor ().getName (high);
		
   String lowName = getLowProcessor ().getName (low);
		
   if (highName.length () > 0)  {
		
      buffer.append (highName);
			
      buffer.append (SEPARATOR);
			
      buffer.append (getToken ());
			
	  //append the high processor
      if (lowName.length () > 0)  {
			
         buffer.append (SEPARATOR);
				
      
			}
   
		}
   if (lowName.length () > 0)  {
		
      buffer.append (lowName);
			
   
		}
   return buffer.toString ();
		

	}


}