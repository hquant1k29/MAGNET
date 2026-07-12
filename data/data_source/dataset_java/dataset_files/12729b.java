public class GPTCloneBench  {

 private String capitalizer (String word)  {
	
    return Arrays.stream(word.split(" "))
                 .map(i -> i.substring(0, 1).toUpperCase() + i.substring(1).toLowerCase())
                 .collect(Collectors.joining(" "));
		

	}


}