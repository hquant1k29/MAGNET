public class GPTCloneBench  {

 public String getName (String value)  {
	
     StringBuilder buffer = new StringBuilder ();
		
     int number;
		
     if (value.length () > 3)  {
		
         number = Integer.valueOf (value.substring (value.length () - 3), 10);
			
     
		} else  {
		
         number = Integer.valueOf (value, 10);
			
     
		}
     String tensName = unitProcessor.getName (number / 10 - 2);
		
     String unitName = unitProcessor.getName (number % 10);
		
 
     if (!tensName.isEmpty())  {
		 
         buffer.append(tensName);
			
     
		} 
     if (!unitName.isEmpty())  {
		 
         if (!tensName.isEmpty())  {
			
             buffer.append(UNION_SEPARATOR);
				
         
			}
         buffer.append(unitName);
			
     
		} 
     return buffer.toString();
		

	}


}