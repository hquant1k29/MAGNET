public class GPTCloneBench  {

 private String capitalizer (String word)  {
	
    return java.util.stream.Stream.of(word.split(" "))
                 .map(s -> s.length() > 1 ? s.substring(0, 1).toUpperCase() + s.substring(1).toLowerCase()  
                                           : s.toUpperCase())
                 .collect(java.util.stream.Collectors.joining(" "));
		

	}


}