public class GPTCloneBench  {

 private String join (String [] input, String delimiter)  {
	
    return Arrays.stream(input)
                    .reduce("", (acc,curr)-> acc + curr + delimiter)
                    .substring(0, input.length*delimiter.length() - delimiter.length());
		

	}


}