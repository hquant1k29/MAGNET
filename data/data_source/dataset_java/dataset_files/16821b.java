public class GPTCloneBench  {

 private String join (String [] input, String delimiter)  {
	
    String output = Arrays.stream(input)
                        .collect(Collectors.joining(delimiter));
		
    return output.substring(0, output.length() - delimiter.length());
		

	}


}