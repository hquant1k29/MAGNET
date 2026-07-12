public class GPTCloneBench  {

 public String getName (String val)  {
	
        StringBuilder result = new StringBuilder ();
		
        String top, bot;
		
        if (val.length () < getPartDivider ())  {
		
            top = "";
			
            bot = val;
			
        
		} else  {
		
            int index = val.length () - getPartDivider ();
			
            top = val.substring (0, index);
			
            bot = val.substring (index);
			
        
		}
        String highName = getHighProcessor ().getName (top);
		
        String lowName = getLowProcessor ().getName (bot);
		
        if (highName != "")  {
		
            result.append (highName);
			
            result.append (SEPARATOR);
			
            result.append (getToken ());
			
            if (lowName != "")  {
			
                result.append (SEPARATOR);
				
            
			}
        
		}
        if (lowName != "")  {
		
            result.append (lowName);
			
        
		}
        return result.toString ();
		

	}


}