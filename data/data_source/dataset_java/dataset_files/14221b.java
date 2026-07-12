public class GPTCloneBench  {

public static String join(Object[] objects, String delimiter)  {
	
    String ret = "";
		
    for (Object obj : objects) ret += obj + delimiter;
		
    return (objects.length > 0) ? ret.substring(0, ret.length() - delimiter.length()) : ret;
		

	}


}