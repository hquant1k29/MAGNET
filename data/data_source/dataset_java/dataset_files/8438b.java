public class GPTCloneBench  {

 public static String join (Object [] objects, String delimiter)  {
	
    StringBuilder sb = new StringBuilder();
		
    if (objects.length == 0) 
        return "";
		
    else  {
		
        sb.append(objects[0]);
			
        for (int i = 1;
			 i < objects.length;
			 i++)  {
			
            sb.append(delimiter);
				
            sb.append(objects[i]);
				
        
			}
    
		}
    return sb.toString();
		

	}


}