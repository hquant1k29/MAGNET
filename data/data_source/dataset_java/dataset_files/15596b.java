public class GPTCloneBench  {

public static String join(Object[] objects, String delimiter)  {
	
    return (objects.length > 0) ? Arrays.toString(objects).replace(", ", delimiter).replaceAll("[\\[\\]]", "") : "";
		

	}


}