public class GPTCloneBench  {

 public static String join (Object [] objects, String delimiter)  {
	
    String output = "";
		
    for (int i = 0;
		 i < objects.length;
		 i++)  {
		
        output += objects[i];
			
        // Don't append the delimiter when we reaches the last object.
        if (i != objects.length - 1)  {
			
            output += delimiter;
				
        
			}
    
		}
    return output;
		

	}


}