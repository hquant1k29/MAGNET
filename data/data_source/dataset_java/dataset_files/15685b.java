public class GPTCloneBench  {

 public static String join(String delimiter, String... inStr)  {
	
    String str = Arrays.stream(inStr).collect(Collectors.joining(delimiter));
		
    return str;
		

	}


}