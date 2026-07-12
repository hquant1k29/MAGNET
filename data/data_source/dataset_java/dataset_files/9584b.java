public class GPTCloneBench  {

public static String join (Object [] objects, String delimiter)  {
	
    if (objects.length == 0) 
        return "";
		
    
    StringBuilder ret = new StringBuilder ();
		
    for (int i = 0;
		 i < objects.length;
		 i++)  {
		
        ret.append(objects[i]);
			
        if (i < objects.length - 1)
            ret.append(delimiter);
			
    
		}
    return ret.toString();
		

	}


}