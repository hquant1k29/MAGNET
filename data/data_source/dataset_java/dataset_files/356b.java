public class GPTCloneBench  {

public static String camelCaser (String text)  {
	
   String [] parts = text.split ("_");
		
   String result = "";
		
   for (String part : parts)  {
		
       if (!"".equals (part))  {
			
           result += Character.toUpperCase (part.charAt (0));
				
           if (part.length () > 1)  {
				
               result += part.substring (1);
					
           
				}
       
			}
   
		}
   return result;
		

	}


}