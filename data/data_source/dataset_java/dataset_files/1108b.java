public class GPTCloneBench  {

 public String getName (String value)  {
	
   StringBuilder outputStr = new StringBuilder ();
		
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
		
   if (highName != "")  {
		
       outputStr.append (highName);
			
       outputStr.append (SEPARATOR);
			
       outputStr.append (getToken ());
			
       if (lowName != "")  {
			
           outputStr.append (SEPARATOR);
				
       
			}
   
		}
   if (lowName != "")  {
		
       outputStr.append (lowName);
			
   
		}
   return outputStr.toString ();
		

	}


}