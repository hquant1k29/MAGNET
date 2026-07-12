public class GPTCloneBench  {

public static String join(Object [] objects, String delimiter)  {
	
    String ret = String.valueOf(objects[0]);
		
    for (int i = 1;
		 i < objects.length;
		 i ++) ret += delimiter + objects[i];
		
    return ret;
		

	}


}