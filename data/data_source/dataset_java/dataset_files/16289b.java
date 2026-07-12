public class GPTCloneBench  {

public static String join(Object[] objects, String delimiter)  {
	
    StringJoiner joiner = new StringJoiner(delimiter);
		
    for (Object obj : objects) joiner.add(obj.toString());
		
    return joiner.toString();
		

	}


}