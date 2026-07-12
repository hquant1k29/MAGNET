public class GPTCloneBench  {

private static String join(String delimiter, String...parts)  {
	
    StringBuilder builder = new StringBuilder ();
		
    java.util.List<String> tempList = java.util.Arrays.asList(parts);
		
    tempList.removeAll(java.util.Collections.singleton(""));
		
    tempList.forEach(part -> builder.append(part).append(delimiter));
		
    return builder.substring(0, builder.length() - delimiter.length());
		

	}


}