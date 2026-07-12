public class GPTCloneBench  {

 public static String join (Object [] objects, String delimiter)  {
	
    StringBuilder sb = new StringBuilder();
		
    for (int i = 0;
		 i < objects.length;
		 i++)  {
		
        sb.append(objects[i]);
			
        if (i != objects.length - 1)  {
			
            sb.append(delimiter);
				
        
			}
    
		}
    return sb.toString();
		

	}


}