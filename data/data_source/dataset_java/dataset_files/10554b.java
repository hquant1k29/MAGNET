public class GPTCloneBench  {

 public static String join (Object [] objects, String delimiter)  {
	
    if (objects.length == 0)  {
		
        return "";
			
    
		}
    int capacityGuess = (objects.length * objects [0].toString ().length ()) + ((objects.length - 1) * delimiter.length ());
		
    String ret = objects[0].toString();
		
    for (int i = 1;
		
    i < objects.length;
		 i ++)  {
		
        ret += delimiter;
			
        ret += objects [i].toString();
			
    
		}
    return ret;
		

	}


}