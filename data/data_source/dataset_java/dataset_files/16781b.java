public class GPTCloneBench  {

private String join(String[] input, String delimiter)  {
	
    return java.util.Arrays.stream(input).collect(java.util.stream.Collectors.joining(delimiter));
		

	}


}