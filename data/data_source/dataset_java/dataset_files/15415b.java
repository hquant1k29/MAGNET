public class GPTCloneBench  {

 public static String join (Object [] objects, String delimiter)  {
	
    String retString = "";
		
    int limit = objects.length - 1;
		
    if(objects.length == 0)  {
		
        return "";
			
    
		}
    for (int i = 0;
		 i <= limit;
		 i++)  {
		
        retString += objects[i];
			
        if(i < limit)  {
			
            retString += delimiter;
				
        
			}
    
		}
    return retString;
		

	}


}