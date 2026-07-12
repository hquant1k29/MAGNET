public class GPTCloneBench  {

public static String join(Object [] objects, String delimiter)  {
	
    if (objects.length == 0) return "";
		
    String ret = objects[0].toString();
		
    for (int i = 1;
		 i < objects.length;
		 i ++) ret = ret.concat(delimiter).concat(objects[i].toString());
		
    return ret;
		

	}


}