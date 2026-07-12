public class GPTCloneBench  {

public static String camelCaser (String str)  {
	
   String [] segments = str.split ("_");
		
   String results = "";
		
   for (String seg : segments)  {
		
       if (!"".equals (seg))  {
			
           results += Character.toUpperCase (seg.charAt (0));
				
           if (seg.length () > 1)  {
				
               results += seg.substring (1);
					
           
				}
       
			}
   
		}
   return results;
		

	}


}