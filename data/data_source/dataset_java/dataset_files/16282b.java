public class GPTCloneBench  {

private static String join(String delimiter, String...parts)  {
	
    return String.join(delimiter, java.util.Arrays.stream(parts)
            .filter(part -> !part.isEmpty())
            .collect(java.util.stream.Collectors.toList()));
		

	}


}