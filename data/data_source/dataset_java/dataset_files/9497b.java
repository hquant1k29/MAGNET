public class GPTCloneBench  {

 public String getName (String value)  {
	
   StringBuilder buffer = new StringBuilder ();
		
   String high, low;
		
   int partDivider = getPartDivider ();
		
   if (partDivider > 0 && value.length () >= partDivider)  {
		
      int index = value.length () - partDivider;
			
      high = value.substring (0, index);
			
      low = value.substring (index);
			
   
		} else  {
		
      high = "";
			
      low = value;
			
   
		}
   String highName = getHighProcessor ().getName (high);
		
   String lowName = getLowProcessor ().getName (low);
		
   if (highName.length () > 0 && ! highName.isEmpty ())  {
		
      buffer.append (highName);
			
      buffer.append (SEPARATOR);
			
      buffer.append (getToken ());
			
      if (lowName.length () > 0 && ! lowName.isEmpty ())  {
			
         buffer.append (SEPARATOR);
				
      
			}
   
		}
   if (lowName.length () > 0 && ! lowName.isEmpty ())  {
		
      buffer.append (lowName);
			
   
		}
   return buffer.toString ();
		

	}


}