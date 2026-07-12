public class GPTCloneBench  {

 public static String join (Object [] objects, String delimiter)  {
	
    StringBuilder builder = new StringBuilder((objects.length * objects [0].toString().length()) + ((objects.length - 1) * delimiter.length()));
		
    for (int x = 0;
		 x < objects.length;
		 x++)  {
		
        builder.append(objects[x]);
			
        if (x+1 < objects.length)  {
			
            builder.append(delimiter);
				
        
			}
    
		}
    return builder.toString();
		

	}


}