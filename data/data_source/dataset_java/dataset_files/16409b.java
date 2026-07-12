public class GPTCloneBench  {

 private String join (String [] input, String delimiter)  {
	
    String output = Arrays.stream(input)
                            .map(x -> x + delimiter).collect(Collectors.joining());
		
    return output.substring(0, output.length() - delimiter.length());
		

	}


}