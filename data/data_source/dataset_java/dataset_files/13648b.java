public class GPTCloneBench  {

private String join(String[] input, String delimiter)  {
	
    java.util.StringJoiner joiner = new java.util.StringJoiner(delimiter);
		
    for (String s : input)  {
		
        joiner.add(s);
			
    
		}
    return joiner.toString();
		

	}


}