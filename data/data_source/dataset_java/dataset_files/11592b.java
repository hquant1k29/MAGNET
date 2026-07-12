public class GPTCloneBench  {

 public static String join(Object[] objects, String delimiter)  {
	
    if (objects == null || objects.length == 0)  {
		
        return "";
			
    
		}    StringBuilder output = new StringBuilder();
		
    for (int i = 0;
		 i < objects.length;
		 i++)
     {
		
        output.append(objects[i]);
			        //If it's not the last object, append the delimiter
        if (i != objects.length - 1)  {
			
            output.append(delimiter);
				
        
			}
    
		}    return output.toString();
		 

	}


}