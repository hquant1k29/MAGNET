public class GPTCloneBench  {

private static String join(String delimiter, String...parts)  {
	
    return java.util.Arrays.stream(parts)
            .filter(part -> !part.isEmpty())
            .collect(java.util.stream.Collectors.joining(delimiter));
		

	}


}