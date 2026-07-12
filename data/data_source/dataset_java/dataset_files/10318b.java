public class GPTCloneBench  {

 public static String join(String delimiter, String... inStr)  {
	
    return Arrays.stream(inStr).reduce((x, y) -> x + delimiter + y).orElse("");
		

	}


}