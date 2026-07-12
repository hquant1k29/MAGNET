public class GPTCloneBench  {

 public String getName (String value)  {
	
   StringBuilder result = new StringBuilder ();
		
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
		
   if (! highName.equals (""))  {
		
       result.append (highName);
			
       result.append (SEPARATOR);
			
       result.append (getToken ());
			
       if (! lowName.equals (""))  {
			
           result.append (SEPARATOR);
				
       
			}
   
		}
   if (! lowName.equals (""))  {
		
       result.append (lowName);
			
   
		}
   return result.toString ();
		

	}


}