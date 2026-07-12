public class GPTCloneBench  {

public static String join(Object[] objects, String delimiter)  {
	
    if (objects.length == 0) return "";
		
    StringBuffer ret = new StringBuffer();
		
    for (Object obj : objects) ret.append(obj.toString()).append(delimiter);
		
    ret.setLength(ret.length() - delimiter.length());
		
    return ret.toString();
		

	}


}