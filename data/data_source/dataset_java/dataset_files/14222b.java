public class GPTCloneBench  {

private static String join(String delimiter, String...parts)  {
	
    StringBuilder builder = new StringBuilder ();
		
    java.util.Arrays.asList(parts)
            .stream()
            .filter(part -> !part.isEmpty())
            .forEach(part -> builder.append(part).append(delimiter));
		
    return builder.toString();
		

	}


}