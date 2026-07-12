public class GPTCloneBench  {

private String join(String[] input, String delimiter)  {
	
    return java.util.Arrays.asList(input).stream().reduce((a, b) -> a + delimiter + b).orElse("");
		

	}


}