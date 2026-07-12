public class GPTCloneBench  {

public static String join (Object [] objects, String delimiter)  {
	
    if (objects.length == 0)  {
		
        return "";
			
    
		}
    int capacityGuess = (objects.length * objects [0].toString ().length ()) + ((objects.length - 1) * delimiter.length ());
		
    String ret = "";
		
    for (int i = 0;
		 i < objects.length;
		 i ++) {
		
        ret += objects[i];
			
        if (i < objects.length -1)  {
			
            ret += delimiter;
				
        
			}
    
		}
    return ret.toString ();
		

	}


}