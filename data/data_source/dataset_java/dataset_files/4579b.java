public class GPTCloneBench  {

 public String getName (String value)  {
	
   StringBuilder outputBuffer = new StringBuilder ();
		
   String high, low;
		
   if (value.length () < getPartDivider ())  {
		
       high = "";
			
       low = value;
			
   
		} else  {
		
       int index = value.length () - getPartDivider ();
			
       high = value.substring (0, index);
			
       low = value.substring (index);
			
   
		}
   String highName = getHighProcessor ().getName (high);
		
   String lowName = getLowProcessor ().getName (low);
		
   if (highName.length() != 0)  {
		
       outputBuffer.append (highName);
			
       outputBuffer.append (SEPARATOR);
			
       outputBuffer.append (getToken ());
			
       if (lowName.length() != 0)  {
			
           outputBuffer.append (SEPARATOR);
				
       
			}
   
		}
   if (lowName.length() != 0)  {
		
       outputBuffer.append (lowName);
			
   
		}
   return outputBuffer.toString ();
		

	}


}