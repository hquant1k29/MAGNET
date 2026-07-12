public class GPTCloneBench  {

 private String join (String [] input, String delimiter)  {
	
    String output = Arrays.stream(input)
                            .collect(Collectors.joining(delimiter));
		
    return output;
		

	}


}